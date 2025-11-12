# 🚀 Início Rápido

## ⚠️ PRÉ-REQUISITO: Docker Desktop

**IMPORTANTE:** Antes de tudo, certifique-se de que o Docker Desktop está instalado e **RODANDO**!

### Instalar Docker Desktop (se ainda não tiver)
1. Baixe em: https://www.docker.com/products/docker-desktop/
2. Instale e reinicie o computador se solicitado
3. **Abra o Docker Desktop** e aguarde até ver "Docker Desktop is running" na bandeja do sistema

### Verificar se o Docker está rodando
```powershell
docker --version
docker ps
```

Se aparecer erro, **abra o Docker Desktop primeiro**!

## ▶️ Rodar a Aplicação

```powershell
docker-compose up --build
```

Ou use o script auxiliar:

```powershell
.\run.ps1 up
```

## 📍 Acesso

- **API**: http://localhost:8080
- **MySQL**: localhost:3306
  - Usuário: `root`
  - Senha: `root123`
  - Database: `demoapp`

## 🧪 Testar a API

### 1. Registrar usuário

```bash
curl -X POST http://localhost:8080/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"João Silva\",\"email\":\"joao@example.com\",\"password\":\"senha123\"}"
```

### 2. Login

```bash
curl -X POST http://localhost:8080/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"email\":\"joao@example.com\",\"password\":\"senha123\"}"
```

Copie o `token` da resposta.

### 3. Criar uma meta

```bash
curl -X POST http://localhost:8080/goals ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI" ^
  -d "{\"title\":\"Aprender Docker\",\"recurring\":\"weekly\"}"
```

### 4. Listar metas

```bash
curl -X GET http://localhost:8080/goals ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

### 5. Listar cursos

```bash
curl -X GET http://localhost:8080/courses ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

### 6. Listar vagas

```bash
curl -X GET http://localhost:8080/jobs ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

## 🛠️ Comandos Úteis

### Ver logs da aplicação
```powershell
docker-compose logs -f app
```

### Ver logs do MySQL
```powershell
docker-compose logs -f mysql
```

### Parar a aplicação
```powershell
docker-compose down
```

### Parar e limpar tudo (remove dados)
```powershell
docker-compose down -v
```

### Reconstruir containers
```powershell
docker-compose up --build --force-recreate
```

## 📝 Dados de Exemplo

A aplicação já vem com alguns dados de exemplo:

- **3 cursos** no catálogo
- **3 vagas** de emprego

Você pode criar suas próprias metas e trilhas através da API!

## 🔑 Autenticação

Todas as rotas (exceto `/auth/register` e `/auth/login`) requerem autenticação via Bearer Token:

```
Authorization: Bearer {seu-token-jwt}
```

O token tem validade de **24 horas**.

## 📂 Arquivos Importantes

- `docker-compose.yml` - Configuração dos containers
- `Dockerfile` - Imagem da aplicação
- `application.properties` - Configurações Spring
- `api-tests.http` - Exemplos de requisições HTTP
- `run.ps1` - Script auxiliar PowerShell

## ⚠️ Troubleshooting

### Porta 8080 já em uso
```powershell
# Parar processo na porta 8080
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

### Porta 3306 já em uso (MySQL)
```powershell
# Parar MySQL local ou mudar a porta no docker-compose.yml
# De: "3306:3306"
# Para: "3307:3306"
```

### Rebuild completo
```powershell
docker-compose down -v
docker-compose build --no-cache
docker-compose up
```

## 🎯 Próximos Passos

1. ✅ Subir a aplicação
2. ✅ Registrar um usuário
3. ✅ Criar algumas metas
4. ✅ Criar uma trilha de aprendizado
5. ✅ Explorar cursos e vagas

Divirta-se! 🎉
