# Script de teste automatizado da API
# Execute: .\test-api.ps1

Write-Host @"
╔═══════════════════════════════════════════╗
║   🧪 TESTE AUTOMATIZADO DA API DEMO      ║
╚═══════════════════════════════════════════╝
"@ -ForegroundColor Cyan

$baseUrl = "http://localhost:8080"
$testsPassed = 0
$testsFailed = 0

function Test-Endpoint {
    param(
        [string]$Name,
        [scriptblock]$Test
    )
    
    Write-Host "`n▶️  $Name" -ForegroundColor Yellow
    try {
        & $Test
        $script:testsPassed++
        Write-Host "   ✅ PASSOU" -ForegroundColor Green
        return $true
    } catch {
        $script:testsFailed++
        Write-Host "   ❌ FALHOU: $_" -ForegroundColor Red
        return $false
    }
}

# Teste 1: Servidor está rodando
Test-Endpoint "Verificando se o servidor está rodando" {
    $response = Invoke-WebRequest -Uri "$baseUrl/auth/login" -Method POST -ErrorAction Stop
    if ($response.StatusCode -ne 200 -and $response.StatusCode -ne 400) {
        throw "Servidor não está respondendo"
    }
}

# Teste 2: Registrar usuário
$token = $null
$userId = $null
Test-Endpoint "Registrando novo usuário" {
    $timestamp = [DateTimeOffset]::UtcNow.ToUnixTimeSeconds()
    $register = @{
        name = "Teste User"
        email = "teste$timestamp@example.com"
        password = "senha123"
    } | ConvertTo-Json

    $response = Invoke-RestMethod -Uri "$baseUrl/auth/register" `
        -Method POST `
        -ContentType "application/json" `
        -Body $register

    if (-not $response.token -or -not $response.user) {
        throw "Resposta de registro inválida"
    }
    
    $script:token = $response.token
    $script:userId = $response.user.id
    Write-Host "   📝 Token: $($token.Substring(0,20))..." -ForegroundColor Gray
    Write-Host "   👤 User ID: $userId" -ForegroundColor Gray
}

if (-not $token) {
    Write-Host "`n❌ Não foi possível obter token. Abortando testes." -ForegroundColor Red
    exit 1
}

$headers = @{
    "Authorization" = "Bearer $token"
    "Content-Type" = "application/json"
}

# Teste 3: Login
Test-Endpoint "Fazendo login com usuário criado" {
    $login = @{
        email = $email
        password = "senha123"
    } | ConvertTo-Json

    $response = Invoke-RestMethod -Uri "$baseUrl/auth/login" `
        -Method POST `
        -ContentType "application/json" `
        -Body $login

    if (-not $response.token) {
        throw "Token não retornado no login"
    }
}

# Teste 4: Criar meta simples
$goalId = $null
Test-Endpoint "Criando meta simples" {
    $goal = @{
        title = "Meta de teste"
        recurring = "weekly"
    } | ConvertTo-Json

    $response = Invoke-RestMethod -Uri "$baseUrl/goals" `
        -Method POST `
        -Headers $headers `
        -Body $goal

    if (-not $response.id) {
        throw "Meta não foi criada"
    }
    
    $script:goalId = $response.id
    Write-Host "   🎯 Goal ID: $goalId" -ForegroundColor Gray
}

# Teste 5: Criar meta com data
Test-Endpoint "Criando meta com data de vencimento" {
    $goal = @{
        title = "Meta com prazo"
        due = "2025-12-31T23:59:59"
        recurring = "daily"
    } | ConvertTo-Json

    $response = Invoke-RestMethod -Uri "$baseUrl/goals" `
        -Method POST `
        -Headers $headers `
        -Body $goal

    if (-not $response.id) {
        throw "Meta com data não foi criada"
    }
}

# Teste 6: Listar metas
Test-Endpoint "Listando todas as metas" {
    $response = Invoke-RestMethod -Uri "$baseUrl/goals" `
        -Method GET `
        -Headers $headers

    if (-not $response.data -or $response.data.Count -lt 2) {
        throw "Não retornou as metas criadas"
    }
    
    Write-Host "   📋 $($response.data.Count) meta(s) encontrada(s)" -ForegroundColor Gray
}

# Teste 7: Criar trilha
$trackId = $null
Test-Endpoint "Criando trilha com módulos" {
    $track = @{
        title = "Trilha de Teste"
        level = "Intermediario"
        skillsTarget = @("Java", "Spring", "Docker")
        durationWeeks = 12
        modules = @(
            @{
                title = "Módulo 1"
                lessons = @("Aula 1", "Aula 2", "Aula 3")
            },
            @{
                title = "Módulo 2"
                lessons = @("Aula 4", "Aula 5")
            }
        )
    } | ConvertTo-Json -Depth 10

    $response = Invoke-RestMethod -Uri "$baseUrl/tracks" `
        -Method POST `
        -Headers $headers `
        -Body $track

    if (-not $response.id -or $response.modules.Count -ne 2) {
        throw "Trilha não foi criada corretamente"
    }
    
    $script:trackId = $response.id
    Write-Host "   📚 Track ID: $trackId" -ForegroundColor Gray
    Write-Host "   📦 $($response.modules.Count) módulo(s) criado(s)" -ForegroundColor Gray
}

# Teste 8: Listar trilhas
Test-Endpoint "Listando todas as trilhas" {
    $response = Invoke-RestMethod -Uri "$baseUrl/tracks" `
        -Method GET `
        -Headers $headers

    if (-not $response.data -or $response.data.Count -lt 1) {
        throw "Trilha não foi encontrada"
    }
    
    Write-Host "   📚 $($response.data.Count) trilha(s) encontrada(s)" -ForegroundColor Gray
}

# Teste 9: Buscar trilha por ID
if ($trackId) {
    Test-Endpoint "Buscando trilha por ID" {
        $response = Invoke-RestMethod -Uri "$baseUrl/tracks/$trackId" `
            -Method GET `
            -Headers $headers

        if ($response.id -ne $trackId) {
            throw "Trilha retornada não corresponde ao ID solicitado"
        }
    }
}

# Teste 10: Listar cursos
Test-Endpoint "Listando cursos do catálogo" {
    $response = Invoke-RestMethod -Uri "$baseUrl/courses" `
        -Method GET `
        -Headers $headers

    if (-not $response.data) {
        throw "Não retornou lista de cursos"
    }
    
    Write-Host "   📖 $($response.data.Count) curso(s) disponível(is)" -ForegroundColor Gray
}

# Teste 11: Listar vagas
Test-Endpoint "Listando vagas disponíveis" {
    $response = Invoke-RestMethod -Uri "$baseUrl/jobs" `
        -Method GET `
        -Headers $headers

    if (-not $response.data) {
        throw "Não retornou lista de vagas"
    }
    
    Write-Host "   💼 $($response.data.Count) vaga(s) disponível(is)" -ForegroundColor Gray
}

# Teste 12: Deletar meta
if ($goalId) {
    Test-Endpoint "Deletando meta" {
        Invoke-RestMethod -Uri "$baseUrl/goals/$goalId" `
            -Method DELETE `
            -Headers $headers | Out-Null
    }
}

# Teste 13: Verificar autenticação sem token
Test-Endpoint "Testando acesso sem autenticação (deve falhar)" {
    try {
        Invoke-RestMethod -Uri "$baseUrl/goals" `
            -Method GET `
            -ErrorAction Stop
        throw "Endpoint deveria requerer autenticação"
    } catch {
        if ($_.Exception.Response.StatusCode -eq 401 -or $_.Exception.Response.StatusCode -eq 403) {
            # Esperado - endpoint está protegido
        } else {
            throw $_
        }
    }
}

# Relatório final
Write-Host @"

╔═══════════════════════════════════════════╗
║          📊 RELATÓRIO DE TESTES          ║
╚═══════════════════════════════════════════╝
"@ -ForegroundColor Cyan

$total = $testsPassed + $testsFailed
Write-Host "Total de testes: $total" -ForegroundColor White
Write-Host "✅ Passou: $testsPassed" -ForegroundColor Green
Write-Host "❌ Falhou: $testsFailed" -ForegroundColor $(if ($testsFailed -gt 0) { "Red" } else { "Green" })

if ($testsFailed -eq 0) {
    Write-Host @"

    🎉 TODOS OS TESTES PASSARAM! 🎉
    
    A API está funcionando perfeitamente!
    
"@ -ForegroundColor Green
    exit 0
} else {
    Write-Host @"

    ⚠️  ALGUNS TESTES FALHARAM
    
    Verifique os logs acima para mais detalhes.
    
"@ -ForegroundColor Yellow
    exit 1
}
