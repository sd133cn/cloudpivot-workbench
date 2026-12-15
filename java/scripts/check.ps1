#requires -version 5
<#
.SYNOPSIS
  云枢业务规则编译校验：javac 编译 apigen/（官方 javadoc 生成的 API 树）+ src/（平台下载的规则文件）+ samples/（示例）。
.DESCRIPTION
  平台「下载」的规则文件（<类名>.java）直接放 src/，就地修改，运行本脚本。
  每个 src/*.java 要求 public 类名 = 文件名（Java 硬性要求，也是平台上传生效的前提）。
  退出码 0 = 编译通过（API 用法与签名正确）；非 0 = 有编译错误，按报错逐条修复后重跑。
  输出同时写入 out/compile.log，便于查看完整错误。
  API 树优先用 apigen/（node scripts/apigen/generate.mjs 生成）；apigen/ 不存在时回退手写 stubs/。
#>
$ErrorActionPreference = 'Stop'
$root  = Split-Path -Parent $PSScriptRoot
$stubs = Join-Path $root 'apigen'
if (-not (Test-Path $stubs)) { $stubs = Join-Path $root 'stubs' }
$src   = Join-Path $root 'src'
$samples = Join-Path $root 'samples'
$out   = Join-Path $root 'out'

$javac = Get-Command javac -ErrorAction SilentlyContinue
if (-not $javac) {
    Write-Host '未找到 javac：请安装 JDK 8+ 并确保 javac 在 PATH 中。' -ForegroundColor Red
    exit 2
}

# src/ 规则文件：平台下载的 <类名>.java 直接放这里就地修改；public 类名必须 = 文件名
$srcFiles = @(Get-ChildItem -Recurse -Path $src -Filter *.java)
if (-not $srcFiles) {
    Write-Host 'src/ 下没有业务规则文件：把平台「下载」的 <类名>.java 放进 src/ 再校验。' -ForegroundColor Red
    exit 2
}
$nameMismatch = @()
foreach ($f in $srcFiles) {
    $stem = $f.BaseName
    if (-not (Select-String -Path $f.FullName -Pattern ('(class|interface|enum)\s+' + [regex]::Escape($stem) + '\b') -Quiet)) {
        $nameMismatch += ('  {0}.java 内找不到与文件名同名的 public 类（类名必须 = 文件名，上传后平台按类名编译）' -f $stem)
    }
}
if ($nameMismatch) {
    Write-Host '文件名与类名不一致：' -ForegroundColor Red
    $nameMismatch | ForEach-Object { Write-Host $_ }
    exit 2
}

# import 白名单：交付方式是整文件上传/粘贴回平台，只允许平台 classpath 已有的 import（生产验证口径）
$allowed = '^(java\.|javax\.|com\.authine\.|org\.json\.)'
$badImports = Select-String -Path $srcFiles.FullName -Pattern '^\s*import\s' |
    ForEach-Object { ($_.Line -replace '^\s*import\s+(static\s+)?', '') -replace ';.*$', '' } |
    Where-Object { $_ -notmatch $allowed }
if ($badImports) {
    Write-Host '警告：存在平台 classpath 白名单之外的 import（上传回平台后无效，请确认或删除）：' -ForegroundColor Yellow
    $badImports | ForEach-Object { Write-Host ("  import {0};" -f $_) }
}

if (Test-Path $out) { Remove-Item -Recurse -Force $out }
New-Item -ItemType Directory -Force -Path $out | Out-Null

$dirs = @($stubs, $src)
if (Test-Path $samples) { $dirs += $samples }
$sources = Get-ChildItem -Recurse -Path $dirs -Filter *.java | ForEach-Object { $_.FullName }
if (-not $sources -or $sources.Count -eq 0) {
    Write-Host 'apigen/（或 stubs/）与 src/ 下没有 .java 文件。' -ForegroundColor Red
    exit 2
}

# javac @argfile：路径逐行加引号，避免空格问题；--release 8 对齐云枢运行时
# argfile 必须用 UTF-8（无 BOM）写：路径可能含中文（仓库副本目录名），ASCII 编码会把非 ASCII 转成
# "?" 导致 javac 报「无效文件名」；JDK 18+ 默认字符集是 UTF-8，javac 按 UTF-8 读 argfile（已实测 JDK 21）
$argfile = Join-Path $out 'sources.txt'
[System.IO.File]::WriteAllLines($argfile, @($sources | ForEach-Object { '"' + ($_ -replace '\\', '/') + '"' }), (New-Object System.Text.UTF8Encoding($false)))

$log = Join-Path $out 'compile.log'
Write-Host ("编译 {0} 个文件（{1} + src）..." -f $sources.Count, (Split-Path -Leaf $stubs))
$output = & $javac.Source --release 8 -encoding UTF-8 -nowarn -d $out "@$argfile" 2>&1 | ForEach-Object { $_.ToString() }
$output | Set-Content -Path $log -Encoding UTF8

if ($LASTEXITCODE -eq 0) {
    Write-Host '编译通过：业务规则 API 用法正确（javac 退出码 0）。' -ForegroundColor Green
    exit 0
} else {
    Write-Host "编译失败（javac 退出码 $LASTEXITCODE），完整输出：$log" -ForegroundColor Red
    $output | Select-Object -First 40 | ForEach-Object { Write-Host $_ }
    exit 1
}
