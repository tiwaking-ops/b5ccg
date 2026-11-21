# B5-0049 self-test for rule-coverage.ps1. Builds synthetic evidence trees in
# a temp dir and asserts the tool's exit code and verdicts for each scenario.
$ErrorActionPreference = 'Stop'
$tool = 'C:\temp\projects\b5ccg\.agent\tools\rule-coverage.ps1'
$root = Join-Path $env:TEMP ('b5-0049-selftest-' + [guid]::NewGuid().ToString('N').Substring(0,8))
New-Item -ItemType Directory -Path $root -Force | Out-Null
$map = Join-Path $root 'MAP.md'
$idx = Join-Path $root 'IDX.md'

$mapText = @'
| Check | Rule | Status | How |
|---|---|---|---|
| `[A] one` | `RB:I/one` | verified | x |
| `[A] two` | `RB:I/two` | verified | x |
'@
Set-Content -Path $map -Value $mapText -Encoding UTF8
$idxText = @'
| Rule ID | Heading | Lines | Blocks | Scope |
|---|---|---|---|---|
| RB:I/one | One | 1-1 | 1 | S1 |
| RB:I/two | Two | 2-2 | 1 | S1 |
'@
Set-Content -Path $idx -Value $idxText -Encoding UTF8

function Run-Tool {
    param([string[]] $Extra)
    $out = & powershell -NoProfile -ExecutionPolicy Bypass -File $tool -Index $idx -Map $map @Extra 2>&1
    return @{ Code = $LASTEXITCODE; Out = ($out | Out-String) }
}

function Make-Run {
    param([string] $Name, [string] $DirName, [hashtable] $Verdicts, [string] $ExtraLine)
    $dir = Join-Path $root $DirName
    New-Item -ItemType Directory -Path $dir -Force | Out-Null
    $lines = @()
    foreach ($k in ($Verdicts.Keys | Sort-Object)) { $lines += ('  [A] ' + $k + ': ' + $Verdicts[$k]) }
    if ($ExtraLine) { $lines += $ExtraLine }
    Set-Content -Path (Join-Path $dir 'A.log') -Value $lines -Encoding UTF8
    $transcript = Join-Path $root ($Name + '_gate.log')
    Set-Content -Path $transcript -Value @('transcript with no check lines') -Encoding UTF8
    return @{ Dir = $dir; Transcript = $transcript }
}

$fails = 0
function Assert-Case {
    param([string] $Label, [int] $Code, [int] $Expect, [string] $Out, [string] $MustContain)
    $ok = ($Code -eq $Expect)
    if (-not $ok) { $script:fails++; Write-Output ("  EXPECTED exit {0}, GOT {1}" -f $Expect, $Code) }
    if ($MustContain -and $Out -notmatch [regex]::Escape($MustContain)) { $script:fails++; $ok = $false; Write-Output ("  MISSING '{0}'" -f $MustContain) }
    Write-Output ("{0} {1} (exit {2}, expected {3})" -f $(if ($ok) { 'PASS' } else { 'FAIL' }), $Label, $Code, $Expect)
}

# case 1: one run, all checks present and passing
$r1 = Make-Run -Name 'run1' -DirName 'out_run1_gate' -Verdicts @{ 'one' = 'PASS'; 'two' = 'PASS' }
$c1 = Run-Tool -Extra @('-GateLog', $r1.Transcript, '-GateLogDir', $r1.Dir)
Assert-Case -Label 'case1 clean run exits 0' -Code $c1.Code -Expect 0 -Out $c1.Out -MustContain 'coverage   :'

# case 2: a mapped check missing from every source -> exit 1
$dir2 = Join-Path $root 'out_run2_gate'
New-Item -ItemType Directory -Path $dir2 -Force | Out-Null
Set-Content -Path (Join-Path $dir2 'A.log') -Value @('  [A] one: PASS') -Encoding UTF8
$tr2 = Join-Path $root 'run2_gate.log'
Set-Content -Path $tr2 -Value @('no checks here') -Encoding UTF8
$c2 = Run-Tool -Extra @('-GateLog', $tr2, '-GateLogDir', $dir2)
Assert-Case -Label 'case2 missing check exits 1' -Code $c2.Code -Expect 1 -Out $c2.Out -MustContain 'check not found in any gate evidence source'

# case 3: two files of the SAME run disagree -> hard conflict, exit 1
$dir3 = Join-Path $root 'out_run3_gate'
New-Item -ItemType Directory -Path $dir3 -Force | Out-Null
Set-Content -Path (Join-Path $dir3 'A.log')  -Value @('  [A] one: PASS', '  [A] two: PASS') -Encoding UTF8
Set-Content -Path (Join-Path $dir3 'B.log')  -Value @('  [A] one: FAIL', '  [A] two: PASS') -Encoding UTF8
$tr3 = Join-Path $root 'run3_gate.log'
Set-Content -Path $tr3 -Value @('  [A] one: PASS', '  [A] two: PASS') -Encoding UTF8
$c3 = Run-Tool -Extra @('-GateLog', $tr3, '-GateLogDir', $dir3)
Assert-Case -Label 'case3 same-run conflict exits 1' -Code $c3.Code -Expect 1 -Out $c3.Out -MustContain 'conflicting verdicts for check'

# case 4: the transcript and the log directory are from DIFFERENT runs and
# disagree -> stale evidence notice, exit 0. The same disagreement inside one
# run (case 3) is a hard conflict.
$dir4 = Join-Path $root 'out_runB_gate'
New-Item -ItemType Directory -Path $dir4 -Force | Out-Null
Set-Content -Path (Join-Path $dir4 'A.log') -Value @('  [A] one: FAIL', '  [A] two: PASS') -Encoding UTF8
$tr4 = Join-Path $root 'runA_gate.log'
Set-Content -Path $tr4 -Value @('  [A] one: PASS', '  [A] two: PASS') -Encoding UTF8
$c4 = Run-Tool -Extra @('-GateLog', $tr4, '-GateLogDir', $dir4)
Assert-Case -Label 'case4 cross-run difference is a notice, exit 0' -Code $c4.Code -Expect 0 -Out $c4.Out -MustContain 'stale evidence'
$c5 = Run-Tool -Extra @('-GateLog', $tr4, '-GateLogDir', $dir4, '-StrictConflicts')
Assert-Case -Label 'case4b strict mode exits 1' -Code $c5.Code -Expect 1 -Out $c5.Out -MustContain 'verdict differs between runs'

# case 5: the transcript and the log directory are TWO VIEWS OF ONE RUN and
# disagree -> hard conflict, exit 1 (this is the case a directory-only
# grouping would have silently downgraded to a notice).
$dir5 = Join-Path $root 'out_runC_gate'
New-Item -ItemType Directory -Path $dir5 -Force | Out-Null
Set-Content -Path (Join-Path $dir5 'A.log') -Value @('  [A] one: FAIL', '  [A] two: PASS') -Encoding UTF8
$tr5 = Join-Path $root 'runC_gate.log'
Set-Content -Path $tr5 -Value @('  [A] one: PASS', '  [A] two: PASS') -Encoding UTF8
$c5b = Run-Tool -Extra @('-GateLog', $tr5, '-GateLogDir', $dir5)
Assert-Case -Label 'case5 one run seen two ways, disagreement exits 1' -Code $c5b.Code -Expect 1 -Out $c5b.Out -MustContain 'conflicting verdicts for check'

# case 6: no evidence at all -> exit 2
$c6 = Run-Tool -Extra @('-GateLog', (Join-Path $root 'nope.log'), '-GateLogDir', (Join-Path $root 'nodir'))
Assert-Case -Label 'case6 no evidence exits 2' -Code $c6.Code -Expect 2 -Out $c6.Out -MustContain 'no gate evidence found'

Write-Output ("SELFTEST failures: {0}" -f $fails)
Remove-Item -LiteralPath $root -Recurse -Force -ErrorAction SilentlyContinue
if ($fails -gt 0) { exit 1 }
exit 0

