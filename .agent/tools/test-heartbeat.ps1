$ErrorActionPreference = 'Stop'
& "C:/temp/projects/b5ccg/.agent/tools/new-heartbeat.ps1" -AgentId "opencode-solar-mini4-05" -State active -LiveClaims "B5-0026" -Javac "25.0.4.1" -Notes "Opencoding in B5-0026 (docs/tooling): process-tax cuts (B2) - boot file, pattern policy, ledger rotation, provenance scope."
exit $LASTEXITCODE