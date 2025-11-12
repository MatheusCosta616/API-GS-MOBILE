# 🧪 Guia Completo de Testes da API

## 🚀 1. Iniciar a Aplicação

```powershell
docker-compose up --build
```

Aguarde até ver a mensagem: `Started DemoApplication`

---

## 👤 2. Autenticação

### Registrar Usuário

**PowerShell:**
```powershell
$register = @{
    name = "João Silva"
    email = "joao@example.com"
    password = "senha123"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/auth/register" `
    -Method POST `
    -ContentType "application/json" `
    -Body $register
```

**CMD (curl):**
```cmd
curl -X POST http://localhost:8080/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"João Silva\",\"email\":\"joao@example.com\",\"password\":\"senha123\"}"
```

**Resposta esperada:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "user": {
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "name": "João Silva",
    "email": "joao@example.com"
  }
}
```

**⚠️ COPIE O TOKEN!** Você vai precisar dele para as próximas requisições.

### Login

**PowerShell:**
```powershell
$login = @{
    email = "joao@example.com"
    password = "senha123"
} | ConvertTo-Json

$response = Invoke-RestMethod -Uri "http://localhost:8080/auth/login" `
    -Method POST `
    -ContentType "application/json" `
    -Body $login

$token = $response.token
Write-Host "Token: $token"
```

**CMD (curl):**
```cmd
curl -X POST http://localhost:8080/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"email\":\"joao@example.com\",\"password\":\"senha123\"}"
```

---

## 🎯 3. Gerenciar Metas (Goals)

### Criar Meta Simples

**PowerShell:**
```powershell
$goal = @{
    title = "Estudar Spring Boot"
    recurring = "weekly"
} | ConvertTo-Json

$headers = @{
    "Authorization" = "Bearer $token"
    "Content-Type" = "application/json"
}

Invoke-RestMethod -Uri "http://localhost:8080/goals" `
    -Method POST `
    -Headers $headers `
    -Body $goal
```

**CMD (curl):**
```cmd
curl -X POST http://localhost:8080/goals ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI" ^
  -d "{\"title\":\"Estudar Spring Boot\",\"recurring\":\"weekly\"}"
```

### Criar Meta com Data

**PowerShell:**
```powershell
$goal = @{
    title = "Finalizar projeto Docker"
    due = "2025-12-31T23:59:59"
    recurring = "daily"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/goals" `
    -Method POST `
    -Headers $headers `
    -Body $goal
```

**CMD (curl):**
```cmd
curl -X POST http://localhost:8080/goals ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI" ^
  -d "{\"title\":\"Finalizar projeto Docker\",\"due\":\"2025-12-31T23:59:59\",\"recurring\":\"daily\"}"
```

### Listar Todas as Metas

**PowerShell:**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/goals" `
    -Method GET `
    -Headers @{ "Authorization" = "Bearer $token" }
```

**CMD (curl):**
```cmd
curl -X GET http://localhost:8080/goals ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

### Deletar Meta

**PowerShell:**
```powershell
$goalId = "550e8400-e29b-41d4-a716-446655440000"  # Substitua pelo ID real
Invoke-RestMethod -Uri "http://localhost:8080/goals/$goalId" `
    -Method DELETE `
    -Headers @{ "Authorization" = "Bearer $token" }
```

**CMD (curl):**
```cmd
curl -X DELETE http://localhost:8080/goals/550e8400-e29b-41d4-a716-446655440000 ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

---

## 📚 4. Gerenciar Trilhas (Tracks)

### Criar Trilha Completa

**PowerShell:**
```powershell
$track = @{
    title = "Trilha Full Stack Java"
    level = "Intermediario"
    skillsTarget = @("Java", "Spring Boot", "React", "Docker", "MySQL")
    durationWeeks = 20
    modules = @(
        @{
            title = "Backend com Spring"
            lessons = @("Spring Core", "Spring Boot", "REST APIs", "JPA")
        },
        @{
            title = "Frontend com React"
            lessons = @("React Basics", "Hooks", "State Management", "API Integration")
        },
        @{
            title = "DevOps Essencial"
            lessons = @("Docker", "Docker Compose", "CI/CD", "Deploy")
        }
    )
} | ConvertTo-Json -Depth 10

Invoke-RestMethod -Uri "http://localhost:8080/tracks" `
    -Method POST `
    -Headers $headers `
    -Body $track
```

**CMD (curl):**
```cmd
curl -X POST http://localhost:8080/tracks ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI" ^
  -d "{\"title\":\"Trilha Backend Java\",\"level\":\"Intermediario\",\"skillsTarget\":[\"Java\",\"Spring\",\"Docker\"],\"durationWeeks\":16,\"modules\":[{\"title\":\"Spring Boot\",\"lessons\":[\"IoC\",\"MVC\",\"Data JPA\"]}]}"
```

### Listar Todas as Trilhas

**PowerShell:**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/tracks" `
    -Method GET `
    -Headers @{ "Authorization" = "Bearer $token" }
```

**CMD (curl):**
```cmd
curl -X GET http://localhost:8080/tracks ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

### Buscar Trilha por ID

**PowerShell:**
```powershell
$trackId = "550e8400-e29b-41d4-a716-446655440000"  # Substitua pelo ID real
Invoke-RestMethod -Uri "http://localhost:8080/tracks/$trackId" `
    -Method GET `
    -Headers @{ "Authorization" = "Bearer $token" }
```

**CMD (curl):**
```cmd
curl -X GET http://localhost:8080/tracks/550e8400-e29b-41d4-a716-446655440000 ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

---

## 📖 5. Catálogo

### Listar Cursos

**PowerShell:**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/courses" `
    -Method GET `
    -Headers @{ "Authorization" = "Bearer $token" }
```

**CMD (curl):**
```cmd
curl -X GET http://localhost:8080/courses ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

**Resposta esperada:**
```json
{
  "data": [
    {
      "id": "...",
      "title": "Spring Boot Completo",
      "provider": "Udemy",
      "hours": 40,
      "badge": "premium"
    },
    {
      "id": "...",
      "title": "Java Básico ao Avançado",
      "provider": "Alura",
      "hours": 60,
      "badge": "premium"
    },
    {
      "id": "...",
      "title": "Introdução ao Docker",
      "provider": "YouTube",
      "hours": 8,
      "badge": "gratuito"
    }
  ]
}
```

### Listar Vagas

**PowerShell:**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/jobs" `
    -Method GET `
    -Headers @{ "Authorization" = "Bearer $token" }
```

**CMD (curl):**
```cmd
curl -X GET http://localhost:8080/jobs ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

**Resposta esperada:**
```json
{
  "data": [
    {
      "id": "...",
      "title": "Desenvolvedor Java Sênior",
      "company": "Tech Corp",
      "location": "São Paulo, SP",
      "remote": true,
      "seniority": "Senior",
      "url": "https://example.com/job1"
    },
    {
      "id": "...",
      "title": "Backend Developer (Spring Boot)",
      "company": "StartupXYZ",
      "location": "Remote",
      "remote": true,
      "seniority": "Pleno",
      "url": "https://example.com/job2"
    },
    {
      "id": "...",
      "title": "Desenvolvedor Full Stack",
      "company": "Digital Solutions",
      "location": "Rio de Janeiro, RJ",
      "remote": false,
      "seniority": "Junior",
      "url": "https://example.com/job3"
    }
  ]
}
```

---

## 🔄 6. Fluxo Completo de Teste

### Script PowerShell Completo

```powershell
# 1. Registrar e fazer login
$register = @{
    name = "Maria Santos"
    email = "maria@example.com"
    password = "senha123"
} | ConvertTo-Json

$response = Invoke-RestMethod -Uri "http://localhost:8080/auth/register" `
    -Method POST `
    -ContentType "application/json" `
    -Body $register

$token = $response.token
Write-Host "✅ Usuário registrado! Token: $($token.Substring(0,20))..." -ForegroundColor Green

$headers = @{
    "Authorization" = "Bearer $token"
    "Content-Type" = "application/json"
}

# 2. Criar metas
Write-Host "`n📝 Criando metas..." -ForegroundColor Cyan
$goal1 = @{ title = "Estudar 2h por dia"; recurring = "daily" } | ConvertTo-Json
$goal2 = @{ title = "Completar 3 cursos"; recurring = "weekly" } | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/goals" -Method POST -Headers $headers -Body $goal1 | Out-Null
Invoke-RestMethod -Uri "http://localhost:8080/goals" -Method POST -Headers $headers -Body $goal2 | Out-Null

# 3. Listar metas
$goals = Invoke-RestMethod -Uri "http://localhost:8080/goals" -Method GET -Headers $headers
Write-Host "✅ $($goals.data.Count) metas criadas!" -ForegroundColor Green

# 4. Criar trilha
Write-Host "`n📚 Criando trilha..." -ForegroundColor Cyan
$track = @{
    title = "Java Básico"
    level = "Iniciante"
    skillsTarget = @("Java", "POO", "Collections")
    durationWeeks = 8
    modules = @(
        @{ title = "Fundamentos"; lessons = @("Variáveis", "Condicionais", "Loops") }
    )
} | ConvertTo-Json -Depth 10

Invoke-RestMethod -Uri "http://localhost:8080/tracks" -Method POST -Headers $headers -Body $track | Out-Null

# 5. Listar tudo
$tracks = Invoke-RestMethod -Uri "http://localhost:8080/tracks" -Method GET -Headers $headers
$courses = Invoke-RestMethod -Uri "http://localhost:8080/courses" -Method GET -Headers $headers
$jobs = Invoke-RestMethod -Uri "http://localhost:8080/jobs" -Method GET -Headers $headers

Write-Host "✅ $($tracks.data.Count) trilha(s) criada(s)!" -ForegroundColor Green
Write-Host "✅ $($courses.data.Count) curso(s) disponível(is)!" -ForegroundColor Green
Write-Host "✅ $($jobs.data.Count) vaga(s) disponível(is)!" -ForegroundColor Green

Write-Host "`n🎉 Teste completo! API funcionando perfeitamente!" -ForegroundColor Green
```

---

## 🐛 Troubleshooting

### Erro de autenticação
```powershell
# Verificar se o token está correto
$token = "seu-token-aqui"
$headers = @{ "Authorization" = "Bearer $token" }
```

### Ver logs em tempo real
```powershell
docker-compose logs -f app
```

### Reiniciar tudo
```powershell
docker-compose down -v
docker-compose up --build
```

---

## 📊 Validações Esperadas

✅ Registro de usuário retorna token
✅ Login com credenciais corretas funciona
✅ Endpoints protegidos requerem token
✅ Metas são associadas ao usuário correto
✅ Trilhas incluem módulos aninhados
✅ Cursos e vagas são listados corretamente

---

## 🎯 Enums Válidos

### Level
- `Iniciante`
- `Intermediario`
- `Avancado`

### Recurring
- `daily`
- `weekly`

### Area (User)
- `Dev`
- `Dados`
- `Produto`
- `UX`
- `Outros`

### Language (User)
- `pt_BR`
- `en`
- `es`

### Theme (User)
- `auto`
- `light`
- `dark`
