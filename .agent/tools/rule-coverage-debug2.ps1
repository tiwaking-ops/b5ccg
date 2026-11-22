#Requires -Version 3.0
<#
.SYNOPSIS
    WP-18c (task B5-0024): rule coverage report against the Playable Slice.

.DESCRIPTION
    How many of the base-rules sections does anything actually exercise? The
    question cannot be answered from the rulebook, which never changes, nor from
    the Java, which carries no rule references. It needs a mapping between the
    two, and this tool reads that mapping from a sidecar file rather than from
    code:

        docs/RULE_COVERAGE_MAP.md    check name -> rule ID, with a status

    A rule counts as covered when the map says a check exercises it. Zero
    .java changes are required by that convention and this tool makes none: it
    reads the index, the map and a gate log, and writes nothing.

    Why the map is separate from the code. Putting these claims in the probes
    would mean editing 181 source files to ask a measurement question, touching
    every compile and every other agent's scope. Doing it here keeps the
    question answerable today and lets the inline comments be added later, one
    scope at a time, without changing what the measurement means.

    Status is the honesty mechanism. A row is either verified (the rulebook text
    was read and states the rule the check enforces) or unverified (plausible but
    unproved). Only verified rows count. Unverified rows are printed but never
    counted, so a guess can raise curiosity or a follow-up row and never a
    percentage.

    Two hard failures, because a map that silently rots is worse than none:
      * a mapped check name absent from every gate evidence source - the check
        was renamed or deleted and its coverage evaporated;
      * an ID absent from docs/RULE_INDEX.md - the index moved on.

    B5-0049: evidence is distributed. A gate run writes one log per test class
    under b5ccg/out_gate/ and a separate console transcript, and the two do not
    carry the same set of check lines. This tool therefore reads every source it
    can find - the transcript given by -GateLog plus every *.log in the gate
    log directory - and merges the verdicts by check name. Two sources that
    disagree about the same check are a conflict and a hard failure, because a
    PASS and a FAIL for one check in one evidence set means no figure derived
    from that set can be trusted.

    Denominator is derived, never hard-coded: every index entry tagged S1, minus
    the chapter-heading containers of two lines that carry no rules of their own
    (see the proposal's section 4). Chapter V stays in; it has real content.

    This script is pure ASCII, like every other tool in .agent/tools/, because
    Windows PowerShell 5.1 mis-reads non-ASCII literals in a BOM-less file. The
    en dash written into the rule index is matched here as an escape.

.OUTPUTS
    Exit 0  report produced (a low number is a measurement, never a failure).
    Exit 1  a mapped check name is missing from the gate log, or an ID is not in
            the rule index.
Write-Output 'INFO: Before exit 2'
    Exit 2  index, map or gate log missing or unreadable. Never 0: an
            unreachable source must not read as "all covered".
#>
[CmdletBinding()]
param(
    [string] $Index,
    [string] $Map,
    [string] $GateLog,
    [string] $GateLogDir,
    [switch] $StrictConflicts
)
Write-Output '=== START TRACE ==='
Write-Output ('INFO: GateLogDir = {0}' -f )
Write-Output ('INFO: GateLog = {0}' -f )
Write-Output ('INFO: gateDirHasLogs = {0}' -f )
Write-Output ('INFO: logSources count = {0}' -f .Count)

Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'

# B5-0049: identify the RUN a piece of evidence belongs to. A gate run leaves
# two views of itself: a console transcript (<name>_gate.log) and a directory of
# per-class logs (out_<name>_gate/). They are ONE run, so a disagreement
# between them is a genuine inconsistency, not stale evidence. Grouping by
# directory alone would have split them into two runs and downgraded a real
# contradiction to a notice.
function Get-RunId {
    param([string] $Path)
    $leafDir = Split-Path (Split-Path $Path -Parent) -Leaf
    $name   = Split-Path $Path -Leaf
    $id = $null
    if ($leafDir -and $leafDir -match '^out.*_gate$') {
        $id = ($leafDir -replace '^out', '') -replace '_gate$', ''
    } elseif ($name -match '^(.*)_gate\.log$') {
        $id = $Matches[1]
    }
    if ($null -eq $id) { $id = $name }
    $id = $id.Trim('_', '-')
    if (-not $id) { $id = $leafDir }
    return $id
}

# The console transcript of the run whose per-class logs live in $GateLogDir.
# The two are two views of ONE run: the directory is out_<id>_gate and the
# transcript is <id>_gate.log in the parent directory (the name may carry a
# leading underscore). Match on the run id, not on an exact file name.
function Get-RunTranscript {
    param([string] $GateLogDir, [string[]] $SearchDirs)
Write-Output 'INFO: Entering auto-detection'
    if (-not $GateLogDir) { return $null }
Write-Output ('auto-detection:  is null: {0}' -f (-not ))
    $leafDir = Split-Path $GateLogDir -Leaf
    $stem = $null
Write-Output 'INFO: leaving auto-detection'
    if ($leafDir -match '^out(.*)_gate$') { $stem = $Matches[1] }
    if (-not $stem) { return $null }
    $stem = $stem.Trim('_', '-')
    if (-not $stem) { return $null }
    $dirs = @()
    $dirs += (Split-Path $GateLogDir -Parent)
    if ($SearchDirs) { $dirs += $SearchDirs }
    foreach ($d in ($dirs | Select-Object -Unique)) {
        if (-not $d -or -not (Test-Path -LiteralPath $d)) { continue }
        $hit = Get-ChildItem -LiteralPath $d -Filter '*_gate.log' -File -ErrorAction SilentlyContinue |
               Where-Object {
                   $n = $_.Name -replace '^_*', '' -replace '_gate\.log$', ''
                   $n -eq $stem
               } | Select-Object -First 1
        if ($hit) { return $hit.FullName }
    }
    return $null
}

# Read a log that another process may still be writing. [System.IO.File]::ReadAllLines
# opens with FileShare.Read and throws on a log another gate run is holding
# open, which would turn "the evidence is live" into a crash. Opening with
# FileShare.ReadWrite reads what is there so far.
function Read-EvidenceLines {
    param([string] $Path)
    $lines = @()
    try {
        $fs = [System.IO.File]::Open($Path, [System.IO.FileMode]::Open,
                                     [System.IO.FileAccess]::Read,
                                     [System.IO.FileShare]::ReadWrite)
        try {
            $sr = New-Object System.IO.StreamReader($fs)
            try { $lines = @($sr.ReadToEnd() -split "`r?`n") } finally { $sr.Dispose() }
        } finally { $fs.Dispose() }
    } catch {
        # Unreadable evidence is not fatal here: it simply contributes no
        # check lines, and the missing-evidence rule reports the consequence.
        $lines = @()
    }
    return $lines
}

$repoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
if (-not $Index)   { $Index   = Join-Path $repoRoot 'docs/RULE_INDEX.md' }
if (-not $Map)     { $Map     = Join-Path $repoRoot 'docs/RULE_COVERAGE_MAP.md' }
Write-Output 'INFO: Entering auto-detection'
if (-not $GateLogDir) {
Write-Output ('auto-detection:  is null: {0}' -f (-not ))
    # The per-class gate logs live in a directory named after the output dir
    # (compile.sh writes "${OUT}_gate"), so find whichever one this tree has.
    $cand = @()
    foreach ($base in @((Join-Path $repoRoot 'b5ccg'), $repoRoot)) {
Write-Output 'INFO: leaving auto-detection'
        if (Test-Path -LiteralPath $base) {
            $cand += Get-ChildItem -LiteralPath $base -Directory -ErrorAction SilentlyContinue |
                     Where-Object { $_.Name -match '^out.*_gate$' }
        }
    }
    $pick = $null
    if ($cand.Count -gt 0) {
        # Prefer a run that has its console transcript. A transcript exists only
        # once the run has finished, so this skips a gate run that is still
        # writing its per-class logs - an incomplete run is not evidence, it is
        # a run in progress.
        $finished = @($cand | Where-Object { Get-RunTranscript -GateLogDir $_.FullName -SearchDirs @($repoRoot) })
        if ($finished.Count -gt 0) {
            $pick = $finished | Sort-Object LastWriteTime -Descending | Select-Object -First 1
        } else {
            $pick = $cand | Sort-Object LastWriteTime -Descending | Select-Object -First 1
        }
    }
    if ($pick) { $GateLogDir = $pick.FullName } else { $GateLogDir = Join-Path $repoRoot 'b5ccg/out_gate' }
}
$gateDirHasLogs = @(Get-ChildItem -LiteralPath $GateLogDir -Filter '*.log' -File -ErrorAction SilentlyContinue).Count -gt 0
if (-not $GateLog) {
    # The transcript and the per-class directory are two views of ONE run.
    # Pair them. Picking an unrelated newer transcript would mix two runs into
    # one evidence set and turn a stale difference into a same-run conflict.
    $paired = Get-RunTranscript -GateLogDir $GateLogDir -SearchDirs @($repoRoot)
    if ($paired) { $GateLog = $paired }
    if (-not $GateLog -and -not $gateDirHasLogs) {
        # No per-class directory to pair with, so any transcript will do.
        $newest = Get-ChildItem -LiteralPath $repoRoot -Filter '*_gate.log' -File -ErrorAction SilentlyContinue |
                  Sort-Object LastWriteTime -Descending | Select-Object -First 1
        if ($newest) { $GateLog = $newest.FullName }
    }
    if (-not $GateLog) {
        $newest = Get-ChildItem -LiteralPath $GateLogDir -Filter '*.log' -File -ErrorAction SilentlyContinue |
                  Sort-Object LastWriteTime -Descending | Select-Object -First 1
        if ($newest) { $GateLog = $newest.FullName }
    }
}

foreach ($pair in @(@('rule index', $Index), @('coverage map', $Map))) {
    if (-not $pair[1] -or -not (Test-Path -LiteralPath $pair[1])) {
Write-Output 'INFO: Before exit 2'
        Write-Output ("[WP-18c] EXIT 2: {0} not found: {1}" -f $pair[0], $(if ($pair[1]) { $pair[1] } else { '<unset>' }))
Write-Output 'INFO: Before exit 2'
        exit 2
    }
}
# The gate log itself is optional now that the per-class directory is a first
# class evidence source, but at least one of the two must carry check lines.
$gateLogPresent = ($GateLog -and (Test-Path -LiteralPath $GateLog))
$gateDirPresent = (Test-Path -LiteralPath $GateLogDir) -and
                   @(Get-ChildItem -LiteralPath $GateLogDir -Filter '*.log' -File -ErrorAction SilentlyContinue).Count -gt 0
if (-not $gateLogPresent -and -not $gateDirPresent) {
Write-Output 'INFO: Before exit 2'
    Write-Output ("[WP-18c] EXIT 2: no gate evidence found (looked for {0} and *.log under {1})" -f $(if ($GateLog) { $GateLog } else { '<unset>' }), $GateLogDir)
    Write-Output "[WP-18c] capture one with: RUN_TESTS=1 sh b5ccg/compile.sh > <name>_gate.log 2>&1"
Write-Output 'INFO: Before exit 2'
    exit 2
}

# ------------------------------------------------------------- the index ----
$indexRows = New-Object System.Collections.Generic.List[object]
foreach ($row in @([System.IO.File]::ReadAllLines($Index) | Where-Object { $_ -match '^\| RB:' })) {
    $cells = ($row -split '\|')
    for ($k = 0; $k -lt $cells.Count; $k++) { $cells[$k] = $cells[$k].Trim() }
    if ($cells.Count -lt 6) { continue }
    $name = ($row -split '\|')[1].Trim()
    if ($name.Contains(' ')) { continue }   # skip any row whose first cell is prose
    $rangeRaw = $cells[3] -replace "[\u2012\u2013\u2014\u2015]", '-'
    if ($rangeRaw -match '^(\d+)-(\d+)$')   { $start = [int]$Matches[1]; $end = [int]$Matches[2] }
    elseif ($rangeRaw -match '^(\d+)$')     { $start = [int]$Matches[1]; $end = [int]$Matches[1] }
    else { continue }
    $blocks = 0
    if ($cells[4] -match '^\d+$') { $blocks = [int]$cells[4] }
    $null = $indexRows.Add([pscustomobject]@{
        Id = $cells[1]; Heading = $cells[2]; Start = $start; End = $end; Blocks = $blocks; Scope = $cells[5]
    })
}
if ($indexRows.Count -eq 0) {
Write-Output 'INFO: Before exit 2'
    Write-Output ("[WP-18c] EXIT 2: {0} carries no rows starting with '| RB:'" -f $Index)
Write-Output 'INFO: Before exit 2'
    exit 2
}

# The denominator: S1 entries that are not 2-line chapter containers. Derived so
# that re-tagging a section changes the denominator in the next report.
$s1 = @($indexRows | Where-Object { $_.Scope -eq 'S1' })
$denominator = @($s1 | Where-Object { -not ($_.End -eq $_.Start + 1 -and $_.Id -match '^RB:(I|II|III|IV|V|VI)$') })

# --------------------------------------------------------------- the map ----
$mapRows = New-Object System.Collections.Generic.List[object]
$lineNo = 0
foreach ($row in [System.IO.File]::ReadAllLines($Map)) {
    $lineNo++
    if ($row -notmatch '^\| `') { continue }
    $cells = ($row -split '\|')
    for ($k = 0; $k -lt $cells.Count; $k++) { $cells[$k] = $cells[$k].Trim() }
    if ($cells.Count -lt 5) { continue }
    $checkName = $cells[1].Trim('`')
    $id        = $cells[2].Trim('`')
    $status    = $cells[3]
    $how       = $cells[4]
    if (-not $checkName -or -not $id) { continue }
    $null = $mapRows.Add([pscustomobject]@{
        CheckName = $checkName; Id = $id; Status = $status; How = $how; Line = $lineNo
    })
}
if ($mapRows.Count -eq 0) {
Write-Output 'INFO: Before exit 2'
    Write-Output ("[WP-18c] EXIT 2: {0} carries no mapping rows" -f $Map)
Write-Output 'INFO: Before exit 2'
    exit 2
}

# ----------------------------------------------------------- the gate log ----
# B5-0049: evidence is distributed, not in one file. A gate run writes one log
# per test class under <out>_gate/ and a console transcript beside it, and the
# two do not carry the same set of check lines. Reading only one of them makes
# mapped checks look missing when they were in fact run. So every source is
# parsed and the verdicts merged by check name.
#
# Runs, not files, are the unit. All files in one directory belong to one gate
# run, so a disagreement inside a directory is a real conflict: the same check
# was run twice in one run and gave two answers, or the run is inconsistent.
# A disagreement ACROSS directories is not a conflict: those are two different
# runs of the tree, and the older one is simply stale. It is reported as a
# notice, because silently preferring the newer run would hide the fact that
# the tree changed between the two. -StrictConflicts turns those notices into
# hard failures for callers that want the stricter reading.
#
# Verdict precedence: the newest run that carries a check wins. A check that
# only the older run carries is still reported, marked as coming from the older
# run, because a missing check is exactly the rot this tool exists to catch.
$logSources = New-Object System.Collections.Generic.List[object]
if ($GateLog -and (Test-Path -LiteralPath $GateLog)) {
    $fi = Get-Item -LiteralPath $GateLog
    $null = $logSources.Add([pscustomobject]@{
        Path = $fi.FullName; Name = $fi.Name; Group = $fi.DirectoryName; Run = (Get-RunId $fi.FullName)
        Stamp = $fi.LastWriteTimeUtc
    })
}
if (Test-Path -LiteralPath $GateLogDir) {
    foreach ($f in (Get-ChildItem -LiteralPath $GateLogDir -Filter '*.log' -File -ErrorAction SilentlyContinue |
                    Sort-Object Name)) {
        if (-not ($logSources | Where-Object { $_.Path -eq $f.FullName })) {
            $null = $logSources.Add([pscustomobject]@{
                Path = $f.FullName; Name = $f.Name; Group = $f.DirectoryName; Run = (Get-RunId $f.FullName)
                Stamp = $f.LastWriteTimeUtc
            })
        }
    }
}
Write-Output ('INFO: logSources.Count = {0}' -f .Count)
if ($logSources.Count -eq 0) {
Write-Output 'INFO: Before exit 2'
    Write-Output ("[WP-18c] EXIT 2: no gate log found (looked for {0} and *.log under {1})" -f $GateLog, $GateLogDir)
Write-Output 'INFO: Before exit 2'
    exit 2
}

# Parse each RUN group, then merge groups newest first.
$groups = @{}
foreach ($src in $logSources) {
    if (-not $groups.ContainsKey($src.Run)) {
        $groups[$src.Run] = [pscustomobject]@{
            Run = $src.Run; Group = $src.Group; Stamp = $src.Stamp
            Files = New-Object System.Collections.Generic.List[string]
            Checks = @{}; Conflicts = @{}
        }
    }
    $g = $groups[$src.Run]
    if ($src.Stamp -gt $g.Stamp) { $g.Stamp = $src.Stamp }
    $null = $g.Files.Add($src.Name)
    foreach ($line in (Read-EvidenceLines $src.Path)) {
        if ($line -match '^\s*(\[^\]]+\]\s+.*?):\s*(PASS|FAIL)\s*$') {
            $name = $Matches[1].Trim()
            $verdict = $Matches[2]
            if ($g.Checks.ContainsKey($name)) {
                if ($g.Checks[$name].Verdict -ne $verdict) {
                    $g.Conflicts[$name] = ('{0} and {1} disagree: {2} vs {3}' -f
                        $g.Checks[$name].Source, $src.Name, $g.Checks[$name].Verdict, $verdict)
                }
            } else {
                $g.Checks[$name] = [pscustomobject]@{ Verdict = $verdict; Source = $src.Name }
            }
        }
    }
}

$orderedGroups = @($groups.Values | Sort-Object Stamp -Descending)

function Normalize-CheckName {
    param([string] $Name)
    # Strip the tag prefix: [TAG] description -> [description
    $normalized = $Name -replace '^\s*\[[^]]+\]\s+', '['
    # Strip section prefixes (S1:, S2:, D1:, D3:, etc.) that gate logs embed
    # in check descriptions but map entries do not carry: [S1: foo -> [foo
    $normalized = $normalized -replace '^\[(S|D)\d+:\s*', '['
    return $normalized
}

$logChecks   = @{}   # check name -> verdict (from the newest run carrying it)
$logWhere    = @{}   # check name -> source file name
$logGroup    = @{}   # check name -> run label
$logConflicts = @{}  # check name -> conflict inside one run
$logNotices  = @{}   # check name -> disagreement between two runs
foreach ($g in $orderedGroups) {
    foreach ($name in $g.Checks.Keys) {
        # Normalize the check name for matching against the map
        $normName = Normalize-CheckName $name
        if (-not $logChecks.ContainsKey($normName)) {
            $logChecks[$normName] = $g.Checks[$name].Verdict
            $logWhere[$normName]  = $g.Checks[$name].Source
            $logGroup[$normName]  = $g.Run
        } elseif ($logChecks[$normName] -ne $g.Checks[$name].Verdict) {
            if (-not $logNotices.ContainsKey($normName)) {
                $logNotices[$normName] = ('run {0} says {1} ({2}), older run {3} says {4}' -f
                    $logGroup[$normName], $logChecks[$normName], $logWhere[$normName], $g.Run, $g.Checks[$name].Verdict)
            }
        }
    }
    foreach ($name in $g.Conflicts.Keys) {
        $logConflicts[$name] = ('in run {0}: {1}' -f $g.Run, $g.Conflicts[$name])
    }
}
if ($logChecks.Count -eq 0) {
Write-Output ('INFO: logSources.Count = {0}' -f .Count)
Write-Output 'INFO: Before exit 2'
    Write-Output ("[WP-18c] EXIT 2: no check lines of the form '  [TAG] name: PASS|FAIL' in {0} source(s)" -f $logSources.Count)
Write-Output 'INFO: Before exit 2'
    exit 2
}
$logSourceList = ($logSources | ForEach-Object { $_.Name }) -join ', '
$logRunList    = ($orderedGroups | ForEach-Object { Split-Path $_.Group -Leaf }) -join ', '

# ------------------------------------------------------------ validation ----
$failures = New-Object System.Collections.Generic.List[object]

foreach ($r in $mapRows) {
    if (-not ($indexRows | Where-Object { $_.Id -eq $r.Id })) {
        $failures.Add([pscustomobject]@{
            Kind = 'id'
            Text = ('map line {0}: ID {1} is not in {2}' -f $r.Line, $r.Id, (Split-Path $Index -Leaf))
        })
    }
    # Normalize the map check name for matching against gate evidence
    $normMapName = Normalize-CheckName $r.CheckName
    if (-not $logChecks.ContainsKey($normMapName)) {
        $failures.Add([pscustomobject]@{
            Kind = 'stale'
            Text = ('map line {0}: check not found in any gate evidence source: {1}' -f $r.Line, $r.CheckName)
        })
    }
    if ($r.Status -ne 'verified' -and $r.Status -ne 'unverified') {
        $failures.Add([pscustomobject]@{
            Kind = 'status'
            Text = ('map line {0}: status must be verified or unverified, found "{1}"' -f $r.Line, $r.Status)
        })
    }
}

# A check whose verdict differs between two files of the SAME run is a
# conflict. Reported per check name, whether or not the map mentions it,
# because a disagreeing evidence set taints every figure derived from it.
foreach ($name in ($logConflicts.Keys | Sort-Object)) {
    $failures.Add([pscustomobject]@{
        Kind = 'conflict'
        Text = ('conflicting verdicts for check "{0}": {1}' -f $name, $logConflicts[$name])
    })
}

# A disagreement between two DIFFERENT runs is stale evidence, not a conflict:
# the newer run wins. It is still a notice, because it means the tree changed
# between the runs. -StrictConflicts promotes notices to failures.
foreach ($name in ($logNotices.Keys | Sort-Object)) {
    if ($StrictConflicts) {
        $failures.Add([pscustomobject]@{
            Kind = 'stale-run'
            Text = ('verdict differs between runs for check "{0}": {1}' -f $name, $logNotices[$name])
        })
    }
}

if ($failures.Count -gt 0) {
    Write-Output ("[WP-18c] FAIL: {0} map problem(s). The coverage figures below would be untrustworthy, so none are printed." -f $failures.Count)
    Write-Output ""
    foreach ($f in $failures) { Write-Output ("  " + $f.Text) }
    exit 1
}

# --------------------------------------------------------------- coverage ----
$covered   = New-Object System.Collections.Generic.List[object]
$uncovered = New-Object System.Collections.Generic.List[object]
$pending   = New-Object System.Collections.Generic.List[object]

foreach ($entry in $denominator) {
    $rows = @($mapRows | Where-Object { $_.Id -eq $entry.Id })
    if ($rows.Count -eq 0) { $uncovered.Add($entry); continue }

    $good = @($rows | Where-Object { $_.Status -eq 'verified' })
    if ($good.Count -eq 0) {
        $pending.Add([pscustomobject]@{ Entry = $entry; Count = $rows.Count })
        $uncovered.Add($entry)
        continue
    }

    $failing = @($good | Where-Object { $logChecks[(Normalize-CheckName $_.CheckName)] -eq 'FAIL' })
    $covered.Add([pscustomobject]@{
        Entry = $entry; Verified = $good.Count; Failing = @($failing).Count
        Checks = (($good | ForEach-Object { $_.CheckName }) -join '; ')
    })
}

$target90 = [int][Math]::Ceiling($denominator.Count * 0.9)
$pct = 0.0
if ($denominator.Count -gt 0) { $pct = [Math]::Round(100.0 * $covered.Count / $denominator.Count, 1) }

Write-Output ("[WP-18c] index      : {0} ({1} rows)" -f (Split-Path $Index -Leaf), $indexRows.Count)
Write-Output ("[WP-18c] map        : {0} ({1} rows, {2} verified, {3} unverified)" -f (Split-Path $Map -Leaf), $mapRows.Count, @($mapRows | Where-Object { $_.Status -eq 'verified' }).Count, @($mapRows | Where-Object { $_.Status -eq 'unverified' }).Count)
Write-Output ('INFO: logSources.Count = {0}' -f .Count)
Write-Output ("[WP-18c] gate log   : {0} source(s), {1} check lines, {2} FAIL" -f $logSources.Count, $logChecks.Count, @($logChecks.Values | Where-Object { $_ -eq 'FAIL' }).Count)
Write-Output ("[WP-18c] evidence   : {0} run(s) read" -f $orderedGroups.Count)
foreach ($g in $orderedGroups) {
    Write-Output ("[WP-18c]   run      : {0}  ({1} file(s), newest stamp {2})" -f $g.Run, $g.Files.Count, $g.Stamp.ToString('u'))
}
Write-Output ("[WP-18c] evidence files: {0}" -f $logSourceList)
Write-Output ""
Write-Output ("[WP-18c] denominator: {0} S1 entries carrying rules ({1} S1 rows minus {2} two-line chapter containers)" -f $denominator.Count, $s1.Count, ($s1.Count - $denominator.Count))
Write-Output ("[WP-18c] covered    : {0}" -f $covered.Count)
Write-Output ("[WP-18c] uncovered  : {0}" -f $uncovered.Count)
Write-Output ("[WP-18c] coverage   : {0}%  (Playable Slice target 90% >= {1} of {2})" -f $pct, $target90, $denominator.Count)
Write-Output ""

if ($covered.Count -gt 0) {
    Write-Output "[WP-18c] covered entries:"
    foreach ($c in ($covered | Sort-Object { $_.Entry.Start })) {
        $flag = ''
        if ($c.Failing -gt 0) { $flag = ('  [' + $c.Failing + ' of ' + $c.Verified + ' mapped check(s) currently FAIL - the rule is exercised, not honoured]') }
        Write-Output ("    {0}  {1}{2}" -f $c.Entry.Id.PadRight(42), $c.Entry.Heading, $flag)
    }
    Write-Output ""
}

if ($pending.Count -gt 0) {
    Write-Output "[WP-18c] mapped but unverified - counted as uncovered, awaiting a human read:"
    foreach ($p in $pending) {
        Write-Output ("    {0}  {1}  ({2} row(s) in the map)" -f $p.Entry.Id.PadRight(42), $p.Entry.Heading, $p.Count)
    }
    Write-Output ""
}

if ($uncovered.Count -gt 0) {
    Write-Output "[WP-18c] uncovered entries (no verified check mapped):"
    foreach ($u in ($uncovered | Sort-Object { $_.Start })) {
        Write-Output ("    {0}  {1}  (lines {2}-{3})" -f $u.Id.PadRight(42), $u.Heading, $u.Start, $u.End)
    }
    Write-Output ""
}

if ($logNotices.Count -gt 0) {
    Write-Output ("[WP-18c] stale evidence - {0} check(s) differ between runs; the newest run is used:" -f $logNotices.Count)
    foreach ($n in ($logNotices.Keys | Sort-Object)) {
        Write-Output ("    {0}  ({1})" -f $n, $logNotices[$n])
    }
    Write-Output ""
}

Write-Output "-- ENCODING: UTF-8 (explicit) --"
exit 0
