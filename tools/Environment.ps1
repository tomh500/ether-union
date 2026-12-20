function Get-EtherJdk {
    param([string]$JavaHome)
    if (!$JavaHome) { $JavaHome = $env:JAVA_HOME }
    if (!$JavaHome) { throw 'Pass -JavaHome pointing to a Java 8 JDK, or set JAVA_HOME.' }
    $jdk = Join-Path ([IO.Path]::GetFullPath($JavaHome)) 'bin'
    foreach ($tool in @('java.exe', 'javac.exe', 'jar.exe')) {
        if (!(Test-Path -LiteralPath (Join-Path $jdk $tool))) { throw "Missing JDK tool: $tool" }
    }
    $javaDetails = & "$jdk/java.exe" '-XshowSettings:properties' '-version' 2>&1
    if (($javaDetails -join "`n") -notmatch 'java.specification.version\s*=\s*1\.8') {
        throw 'This legacy Forge toolchain requires Java 8.'
    }
    return $jdk
}

function Get-EtherMinecraft {
    param([string]$MinecraftDirectory)
    if (!$MinecraftDirectory) { $MinecraftDirectory = $env:ETHER_MINECRAFT_DIR }
    if (!$MinecraftDirectory) { throw 'Pass -MinecraftDirectory, or set ETHER_MINECRAFT_DIR.' }
    $directory = (Resolve-Path -LiteralPath $MinecraftDirectory -ErrorAction Stop).Path
    if (!(Test-Path -LiteralPath "$directory/libraries")) { throw 'The Minecraft installation has no libraries directory.' }
    return $directory
}

function Get-EtherLibraries {
    param([string]$MinecraftDirectory, [switch]$Compile, [switch]$Server)
    return @(Get-ChildItem -LiteralPath "$MinecraftDirectory/libraries" -Recurse -Filter '*.jar' |
        Where-Object {
            $_.Name -notmatch 'natives|twitch-platform|twitch-external|liteloader|guava-15\.0|commons-lang3-3\.1\.' -and
            (!$Compile -or $_.Name -notmatch '^forge-') -and
            (!$Server -or $_.Name -notmatch 'lwjgl|jinput')
        } | ForEach-Object FullName)
}

function Get-EtherClient {
    param([string]$MinecraftDirectory, [string]$Version, [string]$NativesDirectory)
    if (!$Version) { throw 'Pass -Version with the ID of an installed Minecraft 1.7.10 Forge profile.' }
    $jar = Join-Path $MinecraftDirectory "versions/$Version/$Version.jar"
    if (!(Test-Path -LiteralPath $jar)) { throw "Missing installed client JAR: $jar" }
    if (!$NativesDirectory) {
        foreach ($candidate in @("$MinecraftDirectory/versions/$Version/$Version-natives", "$MinecraftDirectory/natives")) {
            if (Test-Path -LiteralPath $candidate) { $NativesDirectory = $candidate; break }
        }
    }
    if (!$NativesDirectory -or !(Test-Path -LiteralPath $NativesDirectory)) {
        throw 'Pass -NativesDirectory with the installed LWJGL 2 Windows native libraries.'
    }
    return @{ Jar = $jar; Natives = (Resolve-Path -LiteralPath $NativesDirectory).Path }
}
