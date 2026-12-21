# Windows PowerShell 5.1, interactive desktop; Windows launch is untested.
# Use a freshly unpacked Windows x64 KEmulator home, native libs included,
# with stock settings, manual updates (AutoUpdate=1), SWT and 1x speed.
# Extract the original JAR; do not rebuild it or change its manifest.
[CmdletBinding()]
param(
    [Parameter(Mandatory=$true)][string]$JavaExe,
    [Parameter(Mandatory=$true)][string]$EmulatorHome,
    [Parameter(Mandatory=$true)][string]$StockJar,
    [string]$OutputRoot = '.\e27-stock-smoke-output'
)
$ErrorActionPreference = 'Stop'
$stamp = [DateTime]::UtcNow.ToString('yyyyMMddTHHmmssZ')
$id = [Guid]::NewGuid().ToString('N').Substring(0,8)
$run = (New-Item -ItemType Directory -Path (Join-Path $OutputRoot "$stamp-$id") -Force).FullName
$meta = Join-Path $run 'environment.txt'
$notes = Join-Path $run 'run-notes.txt'
$expected = '74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646'
function Log([string]$Text) {
    Add-Content -LiteralPath $meta -Value $Text -Encoding UTF8
    Write-Host $Text
}
@'
STOCK SMOKE ONLY (not tick-by-tick parity). Fill this in and send with the logs.
Emulator build/version (About or package label), renderer, device, game speed,
limiter, flush settings, and any deviations from the CP30 baseline:

Menu path in order: screen/option, physical key or click, approximate elapsed
seconds, and what happened. Note selected mode, teams, settings and side.
Follow the normal UI. Prefer fixed teams if a normal menu offers them; for
smoke only, Instant Play is fine if you note the actual teams. Dismiss any
normal tutorial prompts through their displayed controls. Wait until the
lineup and SKIP prompt are gone and the 0-0 banner and ball at centre appear.
Press Pass (MIDP Num 5; physical I on the reference Windows map, otherwise
use your configured Pass key). Note any other input, e.g. a brief Up hold.
Do not pause, enter replay, change speed, or manipulate the game clock.

Record the game window continuously from before Pass through at least 30
wall-clock seconds of active play. Note wall and HUD times at both endpoints.
If recording is unavailable, capture the start/end HUD and keep a wall-clock
time record and continuous observation of active play for at least 30 s.
Evidence filenames, start UTC/HUD, end UTC/HUD, and elapsed wall seconds:

First error/stuck screen, exact text, elapsed time, and last input:
If blocked, capture first-blocker.png (or equivalent) before closing. Don't
retry or bypass it. Close the emulator normally after capture when possible;
if it cannot close, note how you stopped it. Never run CLDC verification.

Operator outcome: PASS (>=30s live and advancing HUD), BLOCKED, or INCONCLUSIVE:
Send this entire run folder (logs and your screenshots/clip), not the game JAR.
'@ | Set-Content -LiteralPath $notes -Encoding UTF8
Write-Host "Evidence folder: $run"
Write-Host "Read $notes before pressing Pass; recording and menu notes are manual."
try {
    Log "UTC: $([DateTime]::UtcNow.ToString('o'))"
    Log "OS: $([Environment]::OSVersion.VersionString); PowerShell: $($PSVersionTable.PSVersion)"
    if ($env:OS -ne 'Windows_NT') { throw 'Run on an interactive Windows desktop.' }
    foreach ($name in @('JAVA_TOOL_OPTIONS','_JAVA_OPTIONS','JDK_JAVA_OPTIONS')) {
        if ([Environment]::GetEnvironmentVariable($name)) {
            throw "$name is set. Use a clean shell for a known JVM command line; no launch attempted."
        }
    }
    $java = (Get-Item -LiteralPath $JavaExe).FullName
    $homePath = (Get-Item -LiteralPath $EmulatorHome).FullName
    $stock = (Get-Item -LiteralPath $StockJar).FullName
    $emu = (Get-Item -LiteralPath (Join-Path $homePath 'KEmulator_x64.jar')).FullName
    $size = (Get-Item -LiteralPath $stock).Length
    $before = (Get-FileHash -LiteralPath $stock -Algorithm SHA256).Hash.ToLowerInvariant()
    Log "Stock JAR: $stock; bytes=$size; sha256=$before"
    if ($before -ne $expected -or $size -ne 8806950) { throw 'Not the checkpoint stock JAR; no launch attempted.' }
    Log "KEmulator JAR: $emu; sha256=$((Get-FileHash -LiteralPath $emu -Algorithm SHA256).Hash)"
    Log "Working directory: $homePath"
    $props = Join-Path $homePath 'property.txt'
    $update = if (Test-Path -LiteralPath $props -PathType Leaf) {
        (Select-String -LiteralPath $props -Pattern '^\s*AutoUpdate\s*=' | Select-Object -Last 1).Line
    }
    Log "KEmulator update setting before launch: $update"
    if ($update -notmatch '^\s*AutoUpdate\s*=\s*1\s*$') {
        throw 'Set AutoUpdate=1 in the clean KEmulator home property.txt (manual update), then run once. No launch attempted.'
    }
    $jOut = Join-Path $run 'java-version.stdout.log'
    $jErr = Join-Path $run 'java-version.stderr.log'
    Log "Version probe: `"$java`" -XshowSettings:properties -version"
    $jp = Start-Process -FilePath $java -ArgumentList '-XshowSettings:properties -version' -WorkingDirectory $homePath -RedirectStandardOutput $jOut -RedirectStandardError $jErr -Wait -PassThru
    $jVersion = (Get-Content -LiteralPath $jErr -Raw) + "`n" + (Get-Content -LiteralPath $jOut -Raw)
    if ($jp.ExitCode -ne 0 -or $jVersion -notmatch '(?m)^(?:java|openjdk) version "1\.8\.' -or $jVersion -notmatch '(?m)^\s*sun\.arch\.data\.model\s*=\s*64\s*$') {
        throw 'A working Windows x64 JDK 8 is required; see java-version logs. No emulator launch attempted.'
    }
    $argsLine = '-XX:ActiveProcessorCount=2 -Xverify:all -jar "{0}" -screen 352x416 -jar "{1}"' -f $emu,$stock
    Log ('Launch: "{0}" {1}' -f $java,$argsLine)
    Log "Launch UTC: $([DateTime]::UtcNow.ToString('o')); no E27 trace, parity or split flags."
    $proc = Start-Process -FilePath $java -ArgumentList $argsLine -WorkingDirectory $homePath -RedirectStandardOutput (Join-Path $run 'kemulator.stdout.log') -RedirectStandardError (Join-Path $run 'kemulator.stderr.log') -Wait -PassThru
    Log "Exit UTC: $([DateTime]::UtcNow.ToString('o')); JVM exit code: $($proc.ExitCode)"
    $after = (Get-FileHash -LiteralPath $stock -Algorithm SHA256).Hash.ToLowerInvariant()
    Log "Stock JAR after launch: sha256=$after"
    if ($after -ne $before) { throw 'Stock JAR hash changed unexpectedly.' }
    if ($proc.ExitCode -ne 0) { throw 'Nonzero JVM exit; see kemulator.stderr.log, kemulator.stdout.log and the first on-screen blocker.' }
    Write-Host 'Process closed. Exit code alone does not pass the test; fill in run-notes.txt with your observations.'
} catch {
    $_.Exception.Message | Set-Content -LiteralPath (Join-Path $run 'first-error.txt') -Encoding UTF8
    Write-Error $_.Exception.Message -ErrorAction Continue
    exit 1
}
