# Rebuilds eFootball2027-PC.jar from source.
# Requires: JDK 11+ on PATH, the original eFootball_2027_Fixed.jar at ..\eFootball_2027_Fixed.jar
$ErrorActionPreference = "Stop"
$here = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $here

$origJar = Resolve-Path "..\eFootball_2027_Fixed.jar"

# 1. compile game sources + microedition implementation + launcher
$srcs = @()
$srcs += Get-ChildItem "game\*.java"      | ForEach-Object { $_.FullName }
$srcs += Get-ChildItem "src" -Recurse -Filter *.java | ForEach-Object { $_.FullName }
$list = Join-Path $env:TEMP "e27_sources.txt"
($srcs | ForEach-Object { '"' + ($_.Replace('\','/')) + '"' }) | Set-Content $list
New-Item -ItemType Directory -Force -Path "classes" | Out-Null
cmd /c "javac -encoding UTF-8 -d classes -Xlint:-options `"@$($list.Replace('\','/'))`""
if ($LASTEXITCODE -ne 0) { throw "compile failed" }

# 2. build the jar: original resources (case-safe inside zip) + port extras + our classes
Add-Type -AssemblyName System.IO.Compression.FileSystem
$src = [System.IO.Compression.ZipFile]::OpenRead($origJar)
if (Test-Path "$here\eFootball2027-PC.jar") { Remove-Item "$here\eFootball2027-PC.jar" -Force }
$out = [System.IO.Compression.ZipFile]::Open("$here\eFootball2027-PC.jar", [System.IO.Compression.ZipArchiveMode]::Create)
foreach ($e in $src.Entries) {
    if ($e.FullName.EndsWith(".class") -or $e.FullName.StartsWith("META-INF")) { continue }
    $n = $out.CreateEntry($e.FullName, [System.IO.Compression.CompressionLevel]::Optimal)
    $s = $e.Open(); $d = $n.Open(); $s.CopyTo($d); $d.Close(); $s.Close()
}
$src.Dispose()
# port extras: derived assets that replace formats phones played natively but
# Java SE cannot (pre-decoded WAV of the AMR crowd loop); shipped under pc/.
if (Test-Path "$here\extras") {
    Get-ChildItem "$here\extras" -Recurse -File | ForEach-Object {
        $rel = "pc/" + $_.FullName.Substring(($here + "\extras").Length + 1).Replace('\','/')
        $n = $out.CreateEntry($rel, [System.IO.Compression.CompressionLevel]::Optimal)
        $s = [IO.File]::OpenRead($_.FullName); $d = $n.Open(); $s.CopyTo($d); $d.Close(); $s.Close()
    }
}
Get-ChildItem "classes" -Recurse -File | ForEach-Object {
    $rel = $_.FullName.Substring(($here + "\classes").Length + 1).Replace('\','/')
    $n = $out.CreateEntry($rel, [System.IO.Compression.CompressionLevel]::Optimal)
    $s = [IO.File]::OpenRead($_.FullName); $d = $n.Open(); $s.CopyTo($d); $d.Close(); $s.Close()
}
$m = $out.CreateEntry("META-INF/MANIFEST.MF")
$w = New-Object System.IO.StreamWriter($m.Open())
$w.Write("Manifest-Version: 1.0`nMain-Class: Main`n"); $w.Close()
$out.Dispose()
Write-Host "Built eFootball2027-PC.jar"
