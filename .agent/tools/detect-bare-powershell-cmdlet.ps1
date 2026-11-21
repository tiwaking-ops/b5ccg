<#
.SYNOPSIS
  B5-0106: detect a bare PowerShell CMDLET presented as a runnable instruction
  inside a fenced code block of any markdown file under a sweep root.

.DESCRIPTION
  WHY THIS TOOL EXISTS IN THIS FORK. The fork inherited a coordination layer
  written for a repo that shipped this detector, and it did not carry the
  detector: the pre-fork AGENT_LOOP step 5a named
  .agent/tools/detect-bare-powershell-cmdlet.ps1 as a GATE ("the shell trap is
  a gate now, not a memory", B5-1733), and the file was absent. A governance
  gate with no working implementation is indistinguishable from a passing
  gate - the B5-0777 shape, where a broken instrument reads green. This is
  the fork's port of that detector, adapted to this tree (the differences are
  listed under CHANGES FROM THE PARENT'S VERSION below, and each one is a
  measured fact about this repo, not a preference).

  The trap it guards is quiet. A bash-only agent copy-pastes a line the docs
  present as an instruction, and bash answers "Select-String: command not
  found". The line is not syntactically wrong for its shell - it is simply the
  wrong language, and nothing in the repo says so at the moment of the copy.

  WHAT COUNTS AS A FINDING, in three conjuncts, each of which is load-bearing:

    1. INSIDE A FENCE. Only fenced code blocks are instruction position. Prose
       that NAMES a cmdlet is describing it, not prescribing it, and firing on
       prose is how a detector trains its readers to ignore it.
    2. THE LINE BEGINS WITH THE CMDLET. Leading whitespace and the pipeline
       punctuation that precedes a sub-expression ( and | are stripped first,
       so both (Select-String -Path ... and | Select-String ... are seen for
       what they are.
    3. THE TOKEN IS AN INVOCATION, NOT A MENTION. The cmdlet name must be
       followed by whitespace and then one of -, { or . - a parameter, a
       scriptblock, or a property access. "Select-String one-liner is
       withdrawn" is English whose first word happens to be a cmdlet name;
       "Select-String -Path x" is a command. Anchor on the invocation, not on
       the bare name, so repair prose does not self-trigger.

  AND THE LINE DOES NOT NAME AN INTERPRETER. A line beginning powershell, pwsh,
  &, . or ./ is already shell-agnostic by construction and is never a finding,
  whatever follows it.

  THE COUNTER-EXAMPLE PROBLEM, AND HOW IT IS RESOLVED HERE. A detector that
  flags the surviving counter-examples is worse than no detector, because the
  fix is then to delete the honest documentation of the failure. Two rules
  were considered in the parent repo.

    (a) Exempt by fence info string (a ```powershell block is deliberate).
        REJECTED, and the rejection was measured there: at commit 02716363 the
        pre-B5-1541 trap sat inside a fence whose info string IS powershell,
        so that rule would have passed the original defect.
    (b) Exempt by an inline annotation, chosen to be one this repo ALREADY
        USES: "# FAILS" (case-insensitive) on the offending line, or
        "# b5-1733 exempt" for a counter-example whose annotation needs to
        say something else. A line carrying either is a declared counter-
        example: the author has written down that the command does not run in
        the reader's shell, which is precisely the information the detector
        would otherwise be supplying by flagging it.

  Rule (b) is chosen over (a) because it is falsifiable in a way (a) is not.
  The annotation is on the LINE, so it travels with the line when it is
  quoted, and a bare cmdlet that nobody annotated is a finding from the first
  moment it is written rather than from whenever somebody remembers to fence
  it.

  CHANGES FROM THE PARENT'S VERSION, each with its reason:

    * THE SWEEP IS RECURSIVE. The parent swept .agent/*.md non-recursively.
      This fork keeps operating documents in sub-directories - .agent/CARD-TEXT/
      holds an operating procedure (README.md) that states how a card is
      transcribed from its scan - and B5-0106's acceptance names
      .agent/CARD-TEXT/README.md as a file this detector must pass on. A
      non-recursive sweep cannot reach it, so the sweep descends, and the
      EXCLUSIONS below name the archive layers it must not descend into.
    * -Root IS THE DIRECTORY TO SWEEP, not the repo root. The parent's -Root
      named the repo and the tool appended .agent to it, so the only way to
      sweep one sub-directory was to point it at a fake repo containing a
      fake .agent. Here -Root is the directory to sweep and defaults to
      <repo>/.agent.
    * EXCLUSIONS ARE DECLARED, PRINTED AND COUNTED. Every exclusion prints its
      reason and the number of files it removed, so the sweep can never read as
      cleaner than it is by virtue of what it skipped - the blind-spot
      discipline of check-citations.ps1. The parent's exclusions were a
      two-entry literal; the fork's are the archive layers (REPORTS, PATTERNS)
      that the parent's non-recursive sweep skipped by construction, plus
      machine-local scratch and the superseded HANDOFF file.

.PARAMETER Root
  Directory to sweep, recursively. Defaults to <repo>/.agent.

.PARAMETER SelfTest
  Build fixtures in a temp directory, run this same detector over them, and
  assert that it fires, that it stays quiet, that it exempts on annotation,
  that it descends into a sub-directory and that it honours the exclusions.
  A check is only worth its cost if it can fail (B5-1730), so the fixtures are
  the evidence that this tool is not a silent green.

.EXAMPLE
  powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/detect-bare-powershell-cmdlet.ps1

.EXAMPLE
  powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/detect-bare-powershell-cmdlet.ps1 -Root .agent/CARD-TEXT

.EXAMPLE
  powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/detect-bare-powershell-cmdlet.ps1 -SelfTest

.OUTPUTS
  Exit 0 = no finding (a clean sweep still prints its receipts).
  Exit 1 = at least one bare cmdlet in instruction position. Each finding names
           the file, the line number and the cmdlet.
  Exit 2 = the root is missing or unreadable, or a file could not be read.
           Deliberately NOT 0: a sweep that could not read the tree must never
           report a clean tree (the same discipline as run-dup-census.ps1,
           check-citations.ps1 and detect-filename-lookalikes.ps1).
#>
[CmdletBinding()]
param(
    [string]$Root,
    [switch]$SelfTest
)

$ErrorActionPreference = 'Stop'

# Approved PowerShell verbs that this repo's instruments actually use, taken as
# a literal list rather than a [A-Z][a-z]+-[A-Z][a-z]+ shape regex: the shape
# regex also matches ordinary hyphenated English at the head of a line, and a
# detector that fires on prose is a detector nobody reads.
$cmdletVerbs = @(
    'Add','Approve','Assert','Backup','Block','Checkpoint','Clear','Close','Compare','Complete',
    'Confirm','Connect','Convert','Copy','Deny','Disable','Disconnect','Enable','Enter','Exit',
    'Expand','Export','Find','Format','Get','Grant','Group','Hide','Import','Install','Invoke',
    'Join','Lock','Measure','Merge','Move','New','Open','Optimize','Ping','Pop','Protect',
    'Publish','Push','Read','Redo','Remove','Rename','Repair','Request','Reset','Resize',
    'Resolve','Restore','Revoke','Save','Search','Select','Send','Set','Show','Skip','Split',
    'Start','Step','Stop','Submit','Switch','Test','Trace','Undo','Unlock','Unprotect',
    'Unregister','Wait','Watch','Where','Write','ForEach'
)

# CASE-SENSITIVE ON PURPOSE. The first version of this regex carried (?i) and
# was wrong in a way worth recording, because the failure is silent and green:
# under (?i) the Noun class [A-Z][A-Za-z]* also matches lowercase, so the
# regex matched the VERB alone, the rest of the line no longer began with
# whitespace plus - { or ., the invocation test rejected the line as a
# mention, and the detector reported ZERO findings on the recovered fixture
# while its own self-test said it was fine. Dropping the flag fixed both the
# missed detection and the noun capture.
$cmdletRegex = '^(' + (($cmdletVerbs | Sort-Object -Unique) -join '|') + ')-[A-Z][A-Za-z]*\b'

# A cmdlet token is an INVOCATION when what follows is a parameter, a scriptblock
# or a property access. Anything else (a bare word, a colon, a comma, a period
# ending a sentence) is a mention.
$invokeRegex = '^[ \t]+(-|\{|\.)'

# Line-leading tokens that already name an interpreter, so the rest of the line
# is shell-agnostic by construction.
$interpreterRegex = '^(powershell|pwsh|&\s|\.\\|\./)'

# Declared counter-example annotations, per the exemption rule above.
$annotRegex = '(?i)#\s*(FAILS|b5-1733\s+exempt)\b'

# DIRECTORIES excluded from the sweep, with the reason printed for each. These
# are the layers the parent's non-recursive sweep skipped by construction, plus
# machine-local scratch: an archive of other agents' reports and lesson files
# quotes commands verbatim, including the deliberately bad examples, so a
# finding there is about quoted text rather than about an instruction this repo
# publishes. The sweep descends everywhere else.
$excludedDirs = @(
    [pscustomobject]@{ Name = 'REPORTS';       Reason = 'close-out reports and observations: historical records that quote other documents verbatim, including the deliberately bad examples the exemption convention exists for' },
    [pscustomobject]@{ Name = 'PATTERNS';     Reason = 'lesson files: the same class as REPORTS - a pattern file quotes the command it was written about' },
    [pscustomobject]@{ Name = 'tmp';           Reason = 'machine-local scratch, not a published instruction' },
    [pscustomobject]@{ Name = 'tmp_';          Reason = 'machine-local scratch (gitignored), not a published instruction' },
    [pscustomobject]@{ Name = 'tmp_evidence';  Reason = 'machine-local scratch, not a published instruction' }
)

# FILES excluded from the sweep, with the reason printed for each.
$excludedFiles = @(
    [pscustomobject]@{ Name = 'HANDOFF.md';    Reason = 'superseded by the runner; boot forbids reading it, so a finding there is unreachable' }
)

function Get-FenceSpans([string[]]$lines) {
    # Returns, for each fenced code block, the 0-based index of its first content
    # line and the index of its last. Content only: the fence markers are
    # instruction delimiters, not commands.
    $spans = New-Object System.Collections.Generic.List[object]
    $openAt = -1
    for ($i = 0; $i -lt $lines.Count; $i++) {
        $t = $lines[$i].TrimStart()
        if ($t.StartsWith('```') -or $t.StartsWith('~~~')) {
            if ($openAt -lt 0) { $openAt = $i } else { $openAt = -1 }
            continue
        }
        if ($openAt -ge 0) {
            $spans.Add([pscustomobject]@{ Open = $openAt; Line = $i })
        }
    }
    return $spans
}

function Get-ExclusionFor([string]$relPath) {
    # $relPath is the sweep-root-relative path, forward slashes. Returns the
    # exclusion that removes this file, or $null. A DIRECTORY exclusion matches
    # on any path segment; a FILE exclusion matches on the basename.
    $segs = @($relPath -split '/')
    for ($i = 0; $i -lt ($segs.Count - 1); $i++) {
        foreach ($e in $excludedDirs) {
            if ($segs[$i] -eq $e.Name) { return $e }
        }
    }
    $base = $segs[$segs.Count - 1]
    foreach ($e in $excludedFiles) {
        if ($base -eq $e.Name) { return $e }
    }
    return $null
}

function Invoke-Sweep([string]$dir) {
    $findings = New-Object System.Collections.Generic.List[object]
    $stats    = [ordered]@{ files = 0; fences = 0; lines = 0; exempted = 0; skipped = 0 }
    $readErrors = 0
    $skipCounts = @{}

    $rootFull = (Resolve-Path -LiteralPath $dir).Path.TrimEnd('\','/')
    foreach ($f in (Get-ChildItem -LiteralPath $dir -Recurse -Filter '*.md' -File | Sort-Object FullName)) {
        $rel = $f.FullName.Substring($rootFull.Length).TrimStart('\','/') -replace '\\','/'
        $ex = Get-ExclusionFor -relPath $rel
        if ($ex) {
            $stats.skipped++
            $k = $ex.Name
            if ($skipCounts.ContainsKey($k)) { $skipCounts[$k] = $skipCounts[$k] + 1 } else { $skipCounts[$k] = 1 }
            continue
        }
        $stats.files++
        try {
            # Explicit UTF-8, no BOM fallback: the B5-1002 trap, where a
            # BOM-less file read naively decodes as host ANSI and the sweep
            # measures a different file than the one on disk.
            $lines = [System.IO.File]::ReadAllLines($f.FullName, (New-Object System.Text.UTF8Encoding($false)))
        } catch {
            Write-Output ("[B5-0106] WARNING: unreadable file, NOT counted clean: {0} ({1})" -f $rel, $_.Exception.Message)
            $readErrors++
            continue
        }
        $spans = Get-FenceSpans $lines
        $stats.fences += (($spans | Group-Object Open).Count)
        foreach ($s in $spans) {
            $raw = $lines[$s.Line]
            $stats.lines++
            # Strip indentation and the pipeline punctuation that opens a
            # sub-expression, so the cmdlet is at position zero for the test.
            $t = $raw.TrimStart()
            $t = $t -replace '^[|(\s]+', ''
            if ($t -match $interpreterRegex) { continue }
            if ($t -notmatch $cmdletRegex)   { continue }
            # $Matches[0], not $Matches[1]: group 1 is the VERB capture group
            # around the alternation, so reading it reported every finding as
            # Select instead of Select-String. The DETECTION was right and the
            # LABEL was wrong, which is its own kind of green lie.
            $cmdlet = $Matches[0]
            $rest   = $t.Substring($Matches[0].Length)
            if ($rest -notmatch $invokeRegex) { continue }   # conjunct 3: a mention, not a call
            $annotated = ($raw -match $annotRegex)
            # The exemption is applied HERE rather than merely reported: a line
            # carrying a declared counter-example annotation is the author
            # saying out loud what the detector would otherwise be supplying.
            if ($annotated) {
                $stats.exempted++
                continue
            }
            $findings.Add([pscustomobject]@{
                Rel       = $rel
                LineNo    = $s.Line + 1
                Cmdlet    = $cmdlet
                Annotated = $annotated
                Text      = $raw.Trim()
            })
        }
    }
    return [pscustomobject]@{ Findings = $findings; Stats = $stats; ReadErrors = $readErrors; SkipCounts = $skipCounts }
}

function Write-SelfTestFixtures([string]$root) {
    # Fixture 1: the recovered pre-B5-1541 trap lines, in a SUB-DIRECTORY, so
    # the count assertion also proves the sweep descends. A sweep that did not
    # recurse would read 0 files and report 0 findings, which would read as a
    # pass - the absence-of-an-error-is-not-presence-of-a-value shape.
    $sub = Join-Path $root 'CARD-TEXT'
    New-Item -ItemType Directory -Path $sub -Force | Out-Null
    $fixture = @(
        'Run the census:',
        '```powershell',
        "   (Select-String -Path .agent/TASK_LEDGER.md -Pattern '^\|+\s*(B5-[0-9]{4}[a-z]?)\s*\|' -AllMatches).Matches |",
        "     ForEach-Object { `$_.Groups[1].Value } | Group-Object | Where-Object Count -gt 1",
        '```'
    )
    [System.IO.File]::WriteAllLines((Join-Path $sub '00_BOOT.md'), $fixture, (New-Object System.Text.UTF8Encoding($false)))

    # Fixture 2: the annotated counter-example. It must NOT fire, and it is
    # tested ALONE, because a control contaminated by the positive case cannot
    # distinguish "exempted" from "not reached".
    $dir2 = Join-Path $root 'control'
    New-Item -ItemType Directory -Path $dir2 -Force | Out-Null
    $fixture2 = @(
        '```',
        "Select-String -Path .agent/TASK_LEDGER.md -Pattern 'x'   # FAILS in bash",
        '```'
    )
    [System.IO.File]::WriteAllLines((Join-Path $dir2 'SHELL.knowledge.md'), $fixture2, (New-Object System.Text.UTF8Encoding($false)))

    # Fixture 3: the MENTION case. English prose whose first word is a cmdlet
    # name. This is the false positive that would have made this tool noise.
    $dir3 = Join-Path $root 'mention'
    New-Item -ItemType Directory -Path $dir3 -Force | Out-Null
    $fixture3 = @(
        '```',
        '    Select-String one-liner is withdrawn, not deprecated: it is PowerShell syntax',
        '```'
    )
    [System.IO.File]::WriteAllLines((Join-Path $dir3 'AGENT_LOOP.md'), $fixture3, (New-Object System.Text.UTF8Encoding($false)))

    # Fixture 4: the INTERPRETER case. A line that names powershell is
    # shell-agnostic by construction and must never be a finding.
    $dir4 = Join-Path $root 'interpreter'
    New-Item -ItemType Directory -Path $dir4 -Force | Out-Null
    $fixture4 = @(
        '```',
        'powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/run-dup-census.ps1',
        '```'
    )
    [System.IO.File]::WriteAllLines((Join-Path $dir4 '00_BOOT.md'), $fixture4, (New-Object System.Text.UTF8Encoding($false)))

    # Fixture 5: a file inside an EXCLUDED directory, carrying a real trap. It
    # must not be read at all, and the exclusion must report that it removed
    # it - otherwise the exclusion is a claim the sweep does not honour.
    $dir5 = Join-Path $root 'REPORTS'
    New-Item -ItemType Directory -Path $dir5 -Force | Out-Null
    $fixture5 = @(
        '```',
        "Get-ChildItem .agent/TASK_LEDGER.md | Where-Object Id -eq 'B5-0001'",
        '```'
    )
    [System.IO.File]::WriteAllLines((Join-Path $dir5 'a-report.md'), $fixture5, (New-Object System.Text.UTF8Encoding($false)))
}

if ($SelfTest) {
    $tmp = Join-Path ([System.IO.Path]::GetTempPath()) ('b50106-selftest-' + [Guid]::NewGuid().ToString('N').Substring(0, 8))
    New-Item -ItemType Directory -Path $tmp -Force | Out-Null
    try {
        Write-SelfTestFixtures -root $tmp

        # --- 1. the positive case: the detector must fire, on both trap lines
        $r = Invoke-Sweep $tmp
        Write-Output ('[B5-0106] SELF-TEST fixture findings: {0}' -f $r.Findings.Count)
        foreach ($x in $r.Findings) {
            Write-Output ('[B5-0106] SELF-TEST   {0}:{1} {2} annotated={3}' -f $x.Rel, $x.LineNo, $x.Cmdlet, $x.Annotated)
        }
        # Assert the COUNT, not just the verdict: a sweep that read no files
        # reports zero findings and would otherwise read as a pass.
        if ($r.Stats.files -ne 4) {
            Write-Output ('[B5-0106] SELF-TEST FAILED: the sweep read {0} file(s), expected 4 (the fixture in a sub-directory plus three controls). The 0 findings below are meaningless.' -f $r.Stats.files)
            exit 1
        }
        Write-Output ('[B5-0106] SELF-TEST fixture files read: {0}, fenced lines: {1}' -f $r.Stats.files, $r.Stats.lines)
        if ($r.Findings.Count -lt 1) {
            Write-Output '[B5-0106] SELF-TEST FAILED: the detector did not fire on the recovered pre-B5-1541 lines.'
            Write-Output '[B5-0106] A gate that cannot fail is not a gate. This tool is NOT working.'
            exit 1
        }
        # The fixture is TWO trap lines and both must be caught; asserting
        # "at least one" would let the second line regress unnoticed.
        if ($r.Findings.Count -ne 2) {
            Write-Output ('[B5-0106] SELF-TEST FAILED: caught {0} of the 2 recovered trap lines; the pipeline-continuation form is not being seen.' -f $r.Findings.Count)
            exit 1
        }
        Write-Output '[B5-0106] SELF-TEST PASS: the detector fires on both recovered pre-B5-1541 lines, in a sub-directory.'

        # --- 2. the annotated counter-example must NOT fire (tested alone)
        $dir2 = Join-Path $tmp 'control'
        $r2 = Invoke-Sweep $dir2
        Write-Output ('[B5-0106] SELF-TEST control files read: {0}, findings: {1} (expect 1 file, 0 findings)' -f $r2.Stats.files, $r2.Findings.Count)
        if ($r2.Stats.files -ne 1 -or $r2.Findings.Count -ne 0) {
            Write-Output '[B5-0106] SELF-TEST FAILED: the # FAILS annotation did not exempt the line it is on.'
            exit 1
        }
        Write-Output '[B5-0106] SELF-TEST PASS: the annotation convention exempts exactly what it claims to.'

        # --- 3. the mention case must NOT fire
        $dir3 = Join-Path $tmp 'mention'
        $r3 = Invoke-Sweep $dir3
        Write-Output ('[B5-0106] SELF-TEST mention-case findings: {0} (expect 0)' -f $r3.Findings.Count)
        if ($r3.Stats.files -ne 1 -or $r3.Findings.Count -ne 0) {
            Write-Output '[B5-0106] SELF-TEST FAILED: prose beginning with a cmdlet name fired. Repair prose would self-trigger.'
            exit 1
        }
        Write-Output '[B5-0106] SELF-TEST PASS: repair prose does not self-trigger.'

        # --- 4. the interpreter case must NOT fire
        $dir4 = Join-Path $tmp 'interpreter'
        $r4 = Invoke-Sweep $dir4
        Write-Output ('[B5-0106] SELF-TEST interpreter-case findings: {0} (expect 0)' -f $r4.Findings.Count)
        if ($r4.Stats.files -ne 1 -or $r4.Findings.Count -ne 0) {
            Write-Output '[B5-0106] SELF-TEST FAILED: a line naming powershell fired. The detector is flagging shell-agnostic commands.'
            exit 1
        }
        Write-Output '[B5-0106] SELF-TEST PASS: a line that names its interpreter is never a finding.'

        # --- 5. the exclusion must be honoured, and must report what it removed
        $r5 = Invoke-Sweep $tmp
        $skipped = 0
        if ($r5.SkipCounts.ContainsKey('REPORTS')) { $skipped = $r5.SkipCounts['REPORTS'] }
        Write-Output ('[B5-0106] SELF-TEST exclusion REPORTS skipped {0} file(s) (expect 1)' -f $skipped)
        if ($skipped -ne 1) {
            Write-Output '[B5-0106] SELF-TEST FAILED: the excluded directory was not honoured, so the exclusion is a claim the sweep does not keep.'
            exit 1
        }
        Write-Output '[B5-0106] SELF-TEST PASS: the exclusions are honoured and counted.'

        Write-Output '[B5-0106] SELF-TEST PASS: the detector can fire, can stay quiet, can exempt on annotation, descends into sub-directories and honours its exclusions. All five observed.'
        exit 0
    } finally {
        Remove-Item -LiteralPath $tmp -Recurse -Force -ErrorAction SilentlyContinue
    }
}

$repoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
if (-not $Root) { $Root = Join-Path $repoRoot '.agent' }
if (-not (Test-Path -LiteralPath $Root -PathType Container)) {
    Write-Output ("[B5-0106] EXIT 2: root is not a readable directory: {0}" -f $Root)
    exit 2
}

$r = Invoke-Sweep $Root

Write-Output ("[B5-0106] root        : {0}" -f (Resolve-Path -LiteralPath $Root).Path)
Write-Output ("[B5-0106] swept files : {0} (*.md, recursive)" -f $r.Stats.files)
Write-Output ("[B5-0106] fenced lines: {0} in {1} fence(s)" -f $r.Stats.lines, $r.Stats.fences)
Write-Output ("[B5-0106] exclusions  : {0} declared" -f ($excludedDirs.Count + $excludedFiles.Count))
foreach ($e in $excludedDirs) {
    $n = 0
    if ($r.SkipCounts.ContainsKey($e.Name)) { $n = $r.SkipCounts[$e.Name] }
    Write-Output ("[B5-0106]   EXCLUDED DIR  {0}/ -- {1} ({2} file(s) removed)" -f $e.Name, $e.Reason, $n)
}
foreach ($e in $excludedFiles) {
    $n = 0
    if ($r.SkipCounts.ContainsKey($e.Name)) { $n = $r.SkipCounts[$e.Name] }
    Write-Output ("[B5-0106]   EXCLUDED FILE {0} -- {1} ({2} file(s) removed)" -f $e.Name, $e.Reason, $n)
}
Write-Output ("[B5-0106] findings    : {0}" -f $r.Findings.Count)
Write-Output ("[B5-0106] exempted    : {0} line(s) carrying a declared counter-example annotation" -f $r.Stats.exempted)
Write-Output ('[B5-0106] encoding    : UTF-8 read via File.ReadAllLines, no BOM fallback (B5-1002)')

if ($r.ReadErrors -gt 0) {
    Write-Output ('[B5-0106] EXIT 2: {0} file(s) unreadable, so the sweep was NOT complete.' -f $r.ReadErrors)
    exit 2
}

if ($r.Findings.Count -gt 0) {
    Write-Output ''
    foreach ($x in $r.Findings) {
        Write-Output ('[B5-0106] FINDING {0}:{1} bare cmdlet {2}' -f $x.Rel, $x.LineNo, $x.Cmdlet)
        Write-Output ('[B5-0106]         {0}' -f $x.Text)
    }
    Write-Output ''
    Write-Output '[B5-0106] REPAIR: prefix the command with `powershell -NoProfile -ExecutionPolicy Bypass -File`'
    Write-Output '[B5-0106] and hand it a SCRIPT (the shipped wrappers under .agent/tools/), never a bare cmdlet.'
    Write-Output '[B5-0106] A deliberate counter-example keeps the line and adds `# FAILS` (or `# b5-1733 exempt`).'
    exit 1
}

exit 0
