param(
    [string]$MinecraftDirectory,
    [string]$JavaHome,
    [Parameter(Mandatory = $true)][string]$Version,
    [string]$NativesDirectory
)
$ErrorActionPreference = 'Stop'
. "$PSScriptRoot/tools/Environment.ps1"
$project = $PSScriptRoot
$tools = Join-Path $project 'tools'
$jdk = Get-EtherJdk $JavaHome
$mc = Get-EtherMinecraft $MinecraftDirectory
$client = Get-EtherClient $mc $Version $NativesDirectory
$libraries = @(Get-EtherLibraries $mc)
$forge = $libraries | Where-Object { $_ -match '[\\/]forge[\\/].*1\.7\.10' } | Select-Object -First 1
$asm = $libraries | Where-Object { $_ -match 'asm-all' } | Select-Object -First 1
if (!$forge -or !$asm) { throw 'Install Minecraft 1.7.10 Forge 10.13.4.1614 and its libraries first.' }
if (!(Test-Path -LiteralPath "$tools/mcp-stable-12/fields.csv")) {
    [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
    Invoke-WebRequest -UseBasicParsing `
        -Uri 'https://maven.minecraftforge.net/de/oceanlabs/mcp/mcp_stable/12-1.7.10/mcp_stable-12-1.7.10.zip' `
        -OutFile "$tools/mcp-stable-12.zip"
    Expand-Archive -LiteralPath "$tools/mcp-stable-12.zip" -DestinationPath "$tools/mcp-stable-12" -Force
}
$game = Join-Path $project 'dev-export'
$null = New-Item -ItemType Directory -Force -Path "$game/mods", "$tools/export-classes", "$tools/classes"
$cp = ($libraries + $client.Jar) -join ';'
& "$jdk/javac.exe" -encoding UTF-8 -source 8 -target 8 -cp $cp -d "$tools/export-classes" "$tools/ExportDev.java"
if ($LASTEXITCODE -ne 0) { throw 'Exporter compilation failed.' }
& "$jdk/jar.exe" cf "$game/mods/ether-dev-export.jar" -C "$tools/export-classes" .
if ($LASTEXITCODE -ne 0) { throw 'Exporter packaging failed.' }
Push-Location $game
try {
    & "$jdk/java.exe" '-Xmx3g' "-Dether.export.inputs=$($client.Jar);$forge" "-Dether.export.output=$tools/forge-1.7.10-srg.jar" `
        "-Djava.library.path=$($client.Natives)" '-cp' $cp net.minecraft.launchwrapper.Launch `
        '--username' EtherDev '--version' $Version '--gameDir' $game '--assetsDir' "$mc/assets" `
        '--assetIndex' '1.7.10' '--uuid' 00000000000000000000000000000001 '--accessToken' 0 `
        '--userProperties' '{}' '--userType' legacy '--tweakClass' cpw.mods.fml.common.launcher.FMLTweaker
    if ($LASTEXITCODE -ne 0) { throw 'Development exporter failed.' }
} finally { Pop-Location }
if (!(Test-Path -LiteralPath "$tools/forge-1.7.10-srg.jar")) { throw 'Exporter produced no development JAR.' }
& "$jdk/javac.exe" -encoding UTF-8 -cp $asm -d "$tools/classes" "$tools/Remap.java"
if ($LASTEXITCODE -ne 0) { throw 'Remapper compilation failed.' }
& "$jdk/java.exe" -cp "$tools/classes;$asm" top.luotiany1.ether.tools.Remap dev "$tools/mcp-stable-12" `
    "$tools/forge-1.7.10-srg.jar" "$tools/forge-1.7.10-mcp.jar"
if ($LASTEXITCODE -ne 0) { throw 'MCP development remapping failed.' }
Write-Output 'DEVELOPMENT_SETUP_OK'
