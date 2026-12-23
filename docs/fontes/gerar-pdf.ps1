# Gera o PDF de uma etapa com o Chrome. Uso: .\gerar-pdf.ps1 etapa-01 etapa-01-embeddings
param([Parameter(Mandatory)][string]$Fonte, [Parameter(Mandatory)][string]$Saida)
$chrome = "$env:ProgramFiles\Google\Chrome\Application\chrome.exe"
$html = ([uri](Join-Path $PSScriptRoot "$Fonte.html")).AbsoluteUri
$pdf = Join-Path (Split-Path $PSScriptRoot) "$Saida.pdf"
$perfil = Join-Path $env:TEMP 'chat-docs-pdf'
$opcoes = '--headless', '--disable-gpu', '--no-pdf-header-footer', "--user-data-dir=`"$perfil`"", "--print-to-pdf=`"$pdf`"", $html
Start-Process $chrome -ArgumentList $opcoes -Wait
Get-Item $pdf | Select-Object Name, Length
