param(
    [string]$MinecraftDirectory,
    [string]$JavaHome,
    [Parameter(Mandatory = $true)][string]$Version,
    [string]$NativesDirectory
)
$ErrorActionPreference = 'Stop'
. "$PSScriptRoot/tools/Environment.ps1"
$jdk = Get-EtherJdk $JavaHome
$mc = Get-EtherMinecraft $MinecraftDirectory
$client = Get-EtherClient $mc $Version $NativesDirectory
$game = Join-Path $PSScriptRoot 'run-client'
$null = New-Item -ItemType Directory -Force -Path "$game/mods"
Copy-Item -LiteralPath "$PSScriptRoot/build/libs/ether-union-1.7.10-0.2.2.jar" -Destination "$game/mods/ether-union.jar" -Force
$cp = (@(Get-EtherLibraries $mc) + $client.Jar) -join ';'
Push-Location $game
try {
    & "$jdk/java.exe" '-Xmx4g' '-Dether.clientSmoke=true' "-Djava.library.path=$($client.Natives)" '-cp' $cp `
        net.minecraft.launchwrapper.Launch '--username' EtherVisual '--version' $Version '--gameDir' $game `
        '--assetsDir' "$mc/assets" '--assetIndex' '1.7.10' '--uuid' 00000000000000000000000000000002 `
        '--accessToken' 0 '--userProperties' '{}' '--userType' legacy `
        '--tweakClass' cpw.mods.fml.common.launcher.FMLTweaker '--width' 1280 '--height' 720
    if ($LASTEXITCODE -ne 0) { throw 'Client process failed.' }
} finally { Pop-Location }
if (!(Select-String -LiteralPath "$game/logs/latest.log" -SimpleMatch 'ETHER_CLIENT_SMOKE_OK' -Quiet)) {
    throw 'Client smoke checks did not complete. Inspect run-client/logs/latest.log.'
}
