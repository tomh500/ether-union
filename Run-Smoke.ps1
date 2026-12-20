param(
    [string]$MinecraftDirectory,
    [string]$JavaHome,
    [Parameter(Mandatory = $true)][string]$ServerJar,
    [Parameter(Mandatory = $true)][string]$EulaFile,
    [switch]$WithPack,
    [switch]$DisableCognition
)
$ErrorActionPreference = 'Stop'
. "$PSScriptRoot/tools/Environment.ps1"
$jdk = Get-EtherJdk $JavaHome
$mc = Get-EtherMinecraft $MinecraftDirectory
$ServerJar = (Resolve-Path -LiteralPath $ServerJar).Path
$EulaFile = (Resolve-Path -LiteralPath $EulaFile).Path
if (!(Select-String -LiteralPath $EulaFile -Pattern '^\s*eula\s*=\s*true\s*$' -Quiet)) {
    throw 'Provide your existing eula.txt after reviewing and accepting the Minecraft server EULA yourself.'
}
$test = Join-Path $PSScriptRoot $(if ($DisableCognition) { 'run-disabled-smoke' } elseif ($WithPack) { 'run-pack-smoke' } else { 'run-smoke' })
$null = New-Item -ItemType Directory -Force -Path "$test/mods"
foreach ($previousMod in Get-ChildItem -LiteralPath "$test/mods" -Filter '*.jar' -File) {
    Remove-Item -LiteralPath $previousMod.FullName
}
Copy-Item -LiteralPath "$PSScriptRoot/build/libs/ether-union-1.7.10-0.2.2.jar" -Destination "$test/mods/ether-union.jar" -Force
Copy-Item -LiteralPath $EulaFile -Destination "$test/eula.txt" -Force
if ($WithPack) {
    foreach ($mod in Get-ChildItem -LiteralPath "$mc/mods" -Filter '*.jar') {
        if ($mod.Name -match 'OptiFine|liteloader|ether-union|^ether-1\.7\.10|^theEther') { continue }
        Copy-Item -LiteralPath $mod.FullName -Destination "$test/mods" -Force
    }
    if (!(Test-Path -LiteralPath "$test/config") -and (Test-Path -LiteralPath "$mc/config")) {
        Copy-Item -LiteralPath "$mc/config" -Destination "$test/config" -Recurse
    }
}
if ($DisableCognition) {
    $null = New-Item -ItemType Directory -Force -Path "$test/config"
    Copy-Item -LiteralPath "$PSScriptRoot/test-config/disabled-cognition.cfg" -Destination "$test/config/ether-cognition.cfg" -Force
}
$properties = Get-Content -LiteralPath "$PSScriptRoot/test-config/server.properties"
$properties = $properties -replace '^level-name=.*$', ('level-name=ether-smoke-' + [Guid]::NewGuid().ToString('N').Substring(0, 8))
$properties = $properties -replace '^server-port=.*$', $(if ($WithPack) { 'server-port=25587' } else { 'server-port=25586' })
[IO.File]::WriteAllLines("$test/server.properties", $properties, (New-Object Text.UTF8Encoding($false)))
$cp = (@(Get-EtherLibraries $mc -Server) + $ServerJar) -join ';'
Push-Location $test
try {
    & "$jdk/java.exe" '-Xmx3g' '-Dether.smoke=true' '-Dlog4j2.formatMsgNoLookups=true' '-cp' $cp `
        net.minecraft.launchwrapper.Launch '--tweakClass' cpw.mods.fml.common.launcher.FMLServerTweaker nogui
    if ($LASTEXITCODE -ne 0) { throw 'Server process failed.' }
} finally { Pop-Location }
if (!(Select-String -LiteralPath "$test/logs/latest.log" -SimpleMatch 'ETHER_SMOKE_OK' -Quiet)) {
    throw 'Smoke checks did not complete. Inspect the test logs.'
}
