# desensitize.ps1 — 就地脱敏：把公司内网信息全仓库替换为占位符。
# 本仓库定位 = 脚手架母版；业务在复制出去的副本里做，母版不携带真实内网地址/webhook/表单编码。
# 用法：pwsh scripts/desensitize.ps1
$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot

$map = [ordered]@{
    '内网映射主机:端口'       = '内网映射主机:端口'   # 公司内网映射地址
    '你的webhookId' = '你的webhookId'       # 真实钉钉 AI 表格 webhook id
    '门户域名:8443'     = '门户域名:8443'       # 公司门户域名
    'MDLDemoFormA001'          = 'MDLDemoFormA001'     # 真实表单编码 → 演示编码
    'MDLDemoFormB001'          = 'MDLDemoFormB001'
    'MDLDemoFormC001'          = 'MDLDemoFormC001'
    '业务工单数据库'                = '业务工单数据库'
    '负责人/主管'               = '负责人/主管'
    '负责人'                     = '负责人'
}

# 1) 文件内容替换（UTF-8 无 BOM；跳过 out/ 生成物与 apigen/ 生成桩）
$exts = @('*.md', '*.java', '*.json', '*.ps1', '*.mjs', '*.js', '*.xml', '*.prefs')
$changed = 0
Get-ChildItem $root -Recurse -File -Include $exts |
    Where-Object { $_.FullName -notmatch '\\out\\' } |
    ForEach-Object {
        $text = [System.IO.File]::ReadAllText($_.FullName, [System.Text.Encoding]::UTF8)
        $orig = $text
        foreach ($k in $map.Keys) { $text = $text.Replace($k, $map[$k]) }
        if ($text -ne $orig) {
            [System.IO.File]::WriteAllText($_.FullName, $text, [System.Text.UTF8Encoding]::new($false))
            $changed++
        }
    }
Write-Host "内容替换：$changed 个文件"

# 2) 文件名 = 类名：含真实表单编码的文件同步改名
Get-ChildItem $root -Recurse -File |
    Where-Object { $_.Name -match 'MDLDemoFormA001|MDLDemoFormB001|MDLDemoFormC001' } |
    ForEach-Object {
        $new = $_.Name
        foreach ($k in $map.Keys) { $new = $new.Replace($k, $map[$k]) }
        if ($new -ne $_.Name) {
            Rename-Item $_.FullName $new
            Write-Host "改名：$($_.Name) -> $new"
        }
    }
Write-Host '脱敏完成'
