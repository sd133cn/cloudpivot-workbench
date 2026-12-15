#requires -version 5
<#
.SYNOPSIS
  把业务规则脚手架复制到目标项目：在目标项目根目录得到 bizrule-scaffold/（stubs + src + scripts）。
.EXAMPLE
  pwsh .agents/skills/cloudpivot-bizrule-java/scripts/init.ps1            # 装到技能所在项目根目录
  pwsh .../init.ps1 -Target D:\Code\my-project                            # 装到指定项目
  pwsh .../init.ps1 -Target D:\Code\my-project -Force                     # 已存在时覆盖 stubs/scripts，保留 src
#>
param(
    [string]$Target = (Split-Path -Parent (Split-Path -Parent (Split-Path -Parent (Split-Path -Parent $PSScriptRoot)))),
    [switch]$Force
)
$ErrorActionPreference = 'Stop'
$template = Join-Path (Split-Path -Parent $PSScriptRoot) 'assets/scaffold'
$dest = Join-Path $Target 'bizrule-scaffold'

if (-not (Test-Path $template)) { Write-Host "模板不存在：$template" -ForegroundColor Red; exit 2 }
if (-not (Test-Path $Target))   { Write-Host "目标目录不存在：$Target" -ForegroundColor Red; exit 2 }

if (Test-Path $dest) {
    if (-not $Force) {
        Write-Host "已存在 $dest（如需刷新 stubs/scripts 且保留 src，加 -Force）" -ForegroundColor Yellow
        exit 0
    }
    foreach ($d in 'stubs', 'scripts', 'samples') {
        $p = Join-Path $dest $d
        if (Test-Path $p) { Remove-Item -Recurse -Force $p }
        Copy-Item -Recurse -Path (Join-Path $template $d) -Destination $p
    }
    Copy-Item -Path (Join-Path $template 'README.md') -Destination $dest -Force
    Write-Host "已更新 $dest（stubs/scripts/samples 覆盖，src 保留）" -ForegroundColor Green
    exit 0
}

Copy-Item -Recurse -Path $template -Destination $dest
Write-Host "脚手架已就绪：$dest" -ForegroundColor Green
Write-Host '  1. 平台下载的 <类名>.java 直接放 src/ 就地修改（类名 = 文件名；从零编写同理；参考 samples/ 示例）'
Write-Host '  2. 运行 scripts/check.ps1 做编译校验，退出码 0 即通过'
