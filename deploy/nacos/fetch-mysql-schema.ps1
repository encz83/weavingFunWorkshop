# 拉取 Nacos 2.2.3 的 MySQL 建表 SQL，放到 mysql/init 目录
# 用法（在 deploy/nacos 目录下执行）：
#   powershell -ExecutionPolicy Bypass -File .\fetch-mysql-schema.ps1

$ErrorActionPreference = "Stop"

$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Definition
$initDir = Join-Path $scriptDir "mysql\init"
if (-not (Test-Path $initDir)) {
    New-Item -ItemType Directory -Path $initDir -Force | Out-Null
}

$target = Join-Path $initDir "nacos-mysql.sql"
$url = "https://raw.githubusercontent.com/alibaba/nacos/2.2.3/distribution/conf/mysql-schema.sql"

Write-Host "Downloading $url ..."
Invoke-WebRequest -Uri $url -OutFile $target -UseBasicParsing
Write-Host "Saved to: $target"
