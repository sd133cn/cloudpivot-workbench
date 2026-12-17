#requires -version 5
<#
.SYNOPSIS
  把本机检测到的 JDK 8 注册进【仓库根】.vscode/settings.json（java.configuration.runtimes），
  让 IDE 的弃用/语法判定对齐云枢引擎（实测 1.8.0_231）。只写根一份：VS Code 只加载
  工作区根的 settings，本仓库固定从根打开；java/.vscode 那份已废弃删除。
.DESCRIPTION
  为什么需要它：redhat.java 扩展自带的语言服务器 JVM 是新版本（如 25），项目若没有解析到
  JavaSE-1.8 运行时，悬停文档/弃用划线会按 LS 自带 JVM 出（出现「@Deprecated since 20」之类
  引擎根本没有的误导）。自动检测对临时新装的 JDK 不可靠，故由本脚本探测实际目录写死注册。
  JDK 8 升级换目录（jdk-8.0.5xx → 8.0.5yy）后重跑一次即可。
  settings.json 由本脚本按固定模板整体重写——不要手改，会被下次运行覆盖。
#>
$ErrorActionPreference = 'Stop'
$root     = Split-Path -Parent $PSScriptRoot          # java/
$repoRoot = Split-Path -Parent $root

# 探测 JDK 8：Adoptium/Oracle 常见目录 + JAVA_HOME，以 bin\javac.exe -version 报 1.8.x 为准
$found = @()
$searchRoots = @('C:\Program Files\Eclipse Adoptium', 'C:\Program Files\Java', $env:JAVA_HOME) |
    Where-Object { $_ -and (Test-Path $_) }
foreach ($sr in $searchRoots) {
    Get-ChildItem $sr -Directory -ErrorAction SilentlyContinue | ForEach-Object {
        $jv = Join-Path $_.FullName 'bin\javac.exe'
        if ((Test-Path $jv) -and ((& $jv -version 2>&1 | Out-String) -match '1\.8\.')) { $found += $_.FullName }
    }
}
if (-not $found) {
    Write-Host '未找到 JDK 8（javac 报 1.8.x）。先安装：winget install -e --id EclipseAdoptium.Temurin.8.JDK' -ForegroundColor Red
    exit 2
}
$jdk8 = $found | Select-Object -Last 1   # 多处时取探测顺序最后一个，仅为确定性

# 占位符换成实际路径。注意不能用 -f 格式化：JSON 对象自带的 { } 会被 -f 当占位符解析而报错
$block = @'
    // ▼▼ 托管块：由 java/scripts/ide-jdk8.ps1 生成，勿手改；JDK 8 升级换目录后重跑该脚本 ▼▼
    "java.configuration.runtimes": [
        {
            "name": "JavaSE-1.8",
            "path": "__JDK8PATH__",
            "default": true
        }
    ]
'@
# JSON 字符串里反斜杠必须转义成 \\；用 String.Replace（非正则）逐个替换，避免 -replace 的转义坑
$block = $block.Replace('__JDK8PATH__', $jdk8.Replace('\', '\\'))

$content = @'
{
    // 防止 Java 语言服务器把 .agents 里的脚手架模板副本一起导入（会与仓库的 API 桩重复报错）
    "java.import.exclusions": [
        "**/node_modules/**",
        "**/.metadata/**",
        "**/archetype-resources/**",
        "**/META-INF/maven/**",
        "**/.agents/**"
    ],
    // 显式锁定（本就是默认值）：本仓库历史上被写过 disabled，导致 LS 吃缓存旧编译配置，
    // 产出高版本 class 配 JavaSE-1.8 构建路径 →「build path incomplete / StringConcatFactory」
    "java.configuration.updateBuildConfiguration": "interactive",
'@ + "`n" + $block + "`n}"

$rootSettings = Join-Path $repoRoot '.vscode\settings.json'
New-Item -ItemType Directory -Force -Path (Split-Path -Parent $rootSettings) | Out-Null
Set-Content -Path $rootSettings -Value $content -Encoding UTF8

# 兜底：JDK 8 也复制一份到 ~/.jdks（jdt.ls 会自动发现该目录下的 JDK；
# 万一 runtimes 注册丢失/路径失效，JavaSE-1.8 容器仍能解析，不至于报 build path incomplete）
$jdks = Join-Path $HOME '.jdks'
$jdksTarget = Join-Path $jdks (Split-Path -Leaf $jdk8)
if (-not (Test-Path $jdksTarget)) {
    New-Item -ItemType Directory -Force -Path $jdks | Out-Null
    Copy-Item $jdk8 $jdks -Recurse -Force
    Write-Host ("已复制 JDK 8 → ~\.jdks（自动发现兜底）")
}

Write-Host ("已注册 JDK 8 → " + $jdk8 + "（写入仓库根 .vscode/settings.json）") -ForegroundColor Green
Write-Host '接着在 VSCode 执行「Java: Clean Java Language Server Workspace」重载生效。'
