# Script para gerenciar a aplicação Docker

param(
    [Parameter(Position=0)]
    [ValidateSet('up', 'down', 'restart', 'logs', 'clean', 'build')]
    [string]$action = 'up'
)

function Show-Help {
    Write-Host ""
    Write-Host "🚀 Gerenciador da API Demo" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "Uso: .\run.ps1 [acao]" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "Ações disponíveis:" -ForegroundColor Green
    Write-Host "  up       - Inicia a aplicação (padrão)" -ForegroundColor White
    Write-Host "  down     - Para a aplicação" -ForegroundColor White
    Write-Host "  restart  - Reinicia a aplicação" -ForegroundColor White
    Write-Host "  logs     - Mostra os logs da aplicação" -ForegroundColor White
    Write-Host "  clean    - Para e remove todos os dados (volumes)" -ForegroundColor White
    Write-Host "  build    - Reconstrói as imagens Docker" -ForegroundColor White
    Write-Host ""
}

switch ($action) {
    'up' {
        Write-Host "🚀 Iniciando aplicação..." -ForegroundColor Green
        docker-compose up -d
        Write-Host ""
        Write-Host "✅ Aplicação iniciada!" -ForegroundColor Green
        Write-Host "📡 API disponível em: http://localhost:8080" -ForegroundColor Cyan
        Write-Host "🗄️  MySQL disponível em: localhost:3306" -ForegroundColor Cyan
        Write-Host ""
        Write-Host "Para ver os logs: .\run.ps1 logs" -ForegroundColor Yellow
    }
    'down' {
        Write-Host "⏹️  Parando aplicação..." -ForegroundColor Yellow
        docker-compose down
        Write-Host "✅ Aplicação parada!" -ForegroundColor Green
    }
    'restart' {
        Write-Host "🔄 Reiniciando aplicação..." -ForegroundColor Yellow
        docker-compose down
        docker-compose up -d
        Write-Host "✅ Aplicação reiniciada!" -ForegroundColor Green
    }
    'logs' {
        Write-Host "📋 Mostrando logs (Ctrl+C para sair)..." -ForegroundColor Cyan
        docker-compose logs -f app
    }
    'clean' {
        Write-Host "🧹 Limpando tudo (dados serão perdidos)..." -ForegroundColor Red
        $confirm = Read-Host "Tem certeza? (s/N)"
        if ($confirm -eq 's' -or $confirm -eq 'S') {
            docker-compose down -v
            Write-Host "✅ Tudo limpo!" -ForegroundColor Green
        } else {
            Write-Host "❌ Operação cancelada" -ForegroundColor Yellow
        }
    }
    'build' {
        Write-Host "🔨 Reconstruindo imagens..." -ForegroundColor Cyan
        docker-compose build --no-cache
        Write-Host "✅ Imagens reconstruídas!" -ForegroundColor Green
    }
    default {
        Show-Help
    }
}
