param(
    [string]$MinecraftDirectory,
    [string]$JavaHome,
    [switch]$CompileOnly
)
$ErrorActionPreference = 'Stop'
. "$PSScriptRoot/tools/Environment.ps1"
$project = $PSScriptRoot
$jdk = Get-EtherJdk $JavaHome
$mc = Get-EtherMinecraft $MinecraftDirectory
$libraries = @(Get-EtherLibraries $mc -Compile)
$tools = Join-Path $project 'tools'
foreach ($dependency in @('forge-1.7.10-mcp.jar', 'forge-1.7.10-srg.jar', 'mcp-stable-12/fields.csv', 'mcp-stable-12/methods.csv')) {
    if (!(Test-Path -LiteralPath "$tools/$dependency")) {
        throw "Missing local development dependency: $dependency. Run Setup-Dev.ps1 first."
    }
}
$out = Join-Path $project 'build/classes'
$null = New-Item -ItemType Directory -Force -Path $out, "$project/build/libs", "$tools/classes"
$cp = (@("$tools/forge-1.7.10-mcp.jar") + $libraries) -join ';'
$sources = @(Get-ChildItem -LiteralPath "$project/src/main/java" -Recurse -Filter '*.java' |
    ForEach-Object { '"' + $_.FullName.Substring($project.Length + 1).Replace('\', '/') + '"' })
[IO.File]::WriteAllLines("$project/build/sources.txt", $sources, (New-Object Text.UTF8Encoding($false)))
Push-Location $project
try {
    & "$jdk/javac.exe" '-J-Duser.language=en' -encoding UTF-8 -source 8 -target 8 -Xmaxerrs 1000 -cp $cp -d $out '@build/sources.txt' 2> "$project/build/compile.log"
    if ($LASTEXITCODE -ne 0) {
        Get-Content -LiteralPath "$project/build/compile.log" -Tail 15
        throw 'Compilation failed.'
    }
} finally { Pop-Location }
Write-Output 'COMPILE_OK'
if ($CompileOnly) { return }
$asm = $libraries | Where-Object { $_ -match 'asm-all' } | Select-Object -First 1
if (!$asm) { throw 'The installation is missing ASM 5.' }
& "$jdk/javac.exe" -encoding UTF-8 -cp $asm -d "$tools/classes" "$tools/Remap.java"
if ($LASTEXITCODE -ne 0) { throw 'Remapper compilation failed.' }
& "$jdk/jar.exe" cf "$project/build/ether-dev.jar" -C $out . -C "$project/src/main/resources" .
if ($LASTEXITCODE -ne 0) { throw 'JAR packaging failed.' }
& "$jdk/java.exe" -cp "$tools/classes;$asm" top.luotiany1.ether.tools.Remap srg "$tools/mcp-stable-12" `
    "$project/build/ether-dev.jar" "$project/build/libs/ether-union-1.7.10-0.2.0.jar" "$tools/forge-1.7.10-srg.jar"
if ($LASTEXITCODE -ne 0) { throw 'Production remapping failed.' }
