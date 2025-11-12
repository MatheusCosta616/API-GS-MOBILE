# API Demo - Spring Boot

API REST simples com autenticação JWT, gerenciamento de metas, trilhas de aprendizado e catálogo de cursos/vagas.

## 🚀 Tecnologias

- Java 21
- Spring Boot 3.5.7
- Spring Data JPA / Hibernate
- Spring Security + JWT
- MySQL 8.0
- Docker & Docker Compose
- Maven

## 📋 Requisitos

- Docker
- Docker Compose

## 🔧 Como Executar

### 1. Subir a aplicação com Docker Compose

```bash
docker-compose up --build
```

A aplicação estará disponível em: `http://localhost:8080`

O MySQL estará disponível em: `localhost:3306`
- Database: `demoapp`
- User: `root`
- Password: `root123`

### 2. Parar os containers

```bash
docker-compose down
```

### 3. Parar e remover volumes (limpar dados)

```bash
docker-compose down -v
```

## 📚 Endpoints da API

### Autenticação

#### Registro
```http
POST /auth/register
Content-Type: application/json

{
  "name": "João Silva",
  "email": "joao@example.com",
  "password": "senha123"
}
```

**Resposta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "user": {
    "id": "uuid",
    "name": "João Silva",
    "email": "joao@example.com"
  }
}
```

#### Login
```http
POST /auth/login
Content-Type: application/json

{
  "email": "joao@example.com",
  "password": "senha123"
}
```

### Metas (Goals)

**Todas as rotas de goals requerem autenticação (Bearer Token)**

#### Listar metas
```http
GET /goals
Authorization: Bearer {token}
```

#### Criar meta
```http
POST /goals
Authorization: Bearer {token}
Content-Type: application/json

{
  "title": "Aprender Spring Boot",
  "due": "2025-12-31T23:59:59",
  "trackId": "uuid-opcional",
  "recurring": "weekly"
}
```

#### Deletar meta
```http
DELETE /goals/{id}
Authorization: Bearer {token}
```

### Trilhas (Tracks)

#### Listar trilhas
```http
GET /tracks
Authorization: Bearer {token}
```

#### Buscar trilha por ID
```http
GET /tracks/{id}
Authorization: Bearer {token}
```

#### Criar trilha
```http
POST /tracks
Authorization: Bearer {token}
Content-Type: application/json

{
  "title": "Trilha Java Backend",
  "level": "Intermediario",
  "skillsTarget": ["Spring Boot", "JPA", "REST API"],
  "durationWeeks": 12,
  "modules": [
    {
      "title": "Fundamentos Spring",
      "lessons": ["IoC e DI", "Spring MVC", "REST"]
    },
    {
      "title": "Persistência de Dados",
      "lessons": ["JPA", "Hibernate", "Repositories"]
    }
  ]
}
```

### Catálogo

#### Listar cursos
```http
GET /courses
Authorization: Bearer {token}
```

#### Listar vagas
```http
GET /jobs
Authorization: Bearer {token}
```

## 🗂️ Estrutura do Projeto

```
src/main/java/com/example/demo/
├── config/              # Configurações (Security, JWT Filter)
├── controller/          # Controllers REST
├── dto/                 # Data Transfer Objects
├── enums/              # Enumerações
├── model/              # Entidades JPA
├── repository/         # Repositórios JPA
└── service/            # Lógica de negócio
```

## 🔐 Autenticação

A API usa JWT (JSON Web Token) para autenticação. Após login/registro, use o token retornado no header:

```
Authorization: Bearer {seu-token-aqui}
```

## 🎯 Enums Disponíveis

- **Level**: `Iniciante`, `Intermediario`, `Avancado`
- **Area**: `Dev`, `Dados`, `Produto`, `UX`, `Outros`
- **Recurring**: `daily`, `weekly`
- **Language**: `pt_BR`, `en`, `es`
- **Theme**: `auto`, `light`, `dark`

## 📝 Notas

- As tabelas são criadas automaticamente pelo Hibernate (ddl-auto=update)
- O token JWT tem validade de 24 horas
- As senhas são criptografadas com BCrypt
- O banco de dados persiste os dados mesmo após reiniciar os containers (volume Docker)

## 🧪 Testando com curl

### Registro
```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{"name":"João Silva","email":"joao@example.com","password":"senha123"}'
```

### Login
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"joao@example.com","password":"senha123"}'
```

### Criar Goal (substitua TOKEN pelo token recebido)
```bash
curl -X POST http://localhost:8080/goals \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer TOKEN" \
  -d '{"title":"Aprender Docker","recurring":"weekly"}'
```

### Listar Goals
```bash
curl -X GET http://localhost:8080/goals \
  -H "Authorization: Bearer TOKEN"
```
