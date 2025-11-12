# 🏗️ Arquitetura do Projeto

## 📐 Visão Geral

```
┌─────────────────┐
│   Docker Host   │
│                 │
│  ┌───────────┐  │
│  │   App     │  │
│  │ (Spring)  │  │
│  │  :8080    │  │
│  └─────┬─────┘  │
│        │        │
│  ┌─────▼─────┐  │
│  │   MySQL   │  │
│  │   :3306   │  │
│  └───────────┘  │
└─────────────────┘
```

## 🗂️ Estrutura de Pacotes

```
com.example.demo
│
├── config/                  # Configurações
│   ├── SecurityConfig       # Spring Security + JWT
│   ├── JwtAuthenticationFilter
│   └── DataInitializer      # Dados iniciais
│
├── controller/              # Endpoints REST
│   ├── AuthController       # /auth/*
│   ├── GoalController       # /goals/*
│   ├── TrackController      # /tracks/*
│   ├── CourseController     # /courses/*
│   └── JobController        # /jobs/*
│
├── dto/                     # Data Transfer Objects
│   ├── Auth*                # DTOs de autenticação
│   ├── Goal*                # DTOs de metas
│   ├── Track*               # DTOs de trilhas
│   └── *ListResponse        # Respostas de listagem
│
├── enums/                   # Enumerações
│   ├── Level                # Níveis de experiência
│   ├── Area                 # Áreas de atuação
│   ├── Recurring            # Tipos de recorrência
│   ├── Language             # Idiomas
│   └── Theme                # Temas visuais
│
├── model/                   # Entidades JPA
│   ├── User                 # Usuário do sistema
│   ├── Goal                 # Metas do usuário
│   ├── Track                # Trilhas de aprendizado
│   ├── TrackModule          # Módulos das trilhas
│   ├── Course               # Cursos do catálogo
│   └── Job                  # Vagas de emprego
│
├── repository/              # Repositórios JPA
│   ├── UserRepository
│   ├── GoalRepository
│   ├── TrackRepository
│   ├── CourseRepository
│   └── JobRepository
│
└── service/                 # Lógica de negócio
    ├── JwtService           # Geração/validação JWT
    ├── AuthService          # Autenticação
    ├── GoalService          # Gerenciamento de metas
    ├── TrackService         # Gerenciamento de trilhas
    ├── CourseService        # Listagem de cursos
    └── JobService           # Listagem de vagas
```

## 🔄 Fluxo de Autenticação

```
Cliente                   API                    JWT Service           Database
  │                        │                          │                    │
  │──POST /auth/register──▶│                          │                    │
  │  {name,email,pass}     │                          │                    │
  │                        │──hash password──────────▶│                    │
  │                        │                          │                    │
  │                        │──save user──────────────────────────────────▶│
  │                        │                          │                    │
  │                        │──generate token─────────▶│                    │
  │                        │◀─────token───────────────│                    │
  │                        │                          │                    │
  │◀─{token, user}─────────│                          │                    │
  │                        │                          │                    │
  │──POST /goals───────────▶│                          │                    │
  │  Bearer: token         │                          │                    │
  │                        │──validate token─────────▶│                    │
  │                        │◀─────userId──────────────│                    │
  │                        │                          │                    │
  │                        │──create goal─────────────────────────────────▶│
  │◀─{goal}────────────────│                          │                    │
```

## 🛡️ Segurança

### JWT Token
- **Algoritmo**: HS256 (HMAC-SHA256)
- **Validade**: 24 horas
- **Payload**: userId (UUID)

### Senhas
- **Hash**: BCrypt
- **Rounds**: 10 (padrão BCrypt)

### Endpoints Públicos
- `POST /auth/register`
- `POST /auth/login`

### Endpoints Protegidos
Todos os demais requerem `Authorization: Bearer {token}`

## 🗄️ Modelo de Dados

### Relacionamentos

```
User (1) ──────── (N) Goal
                       │
                       │ (trackId opcional)
                       │
                       ▼
Track (1) ─────── (N) TrackModule

Course (standalone)
Job (standalone)
```

### Tabelas Principais

#### users
- id (UUID, PK)
- name
- email (unique)
- password_hash
- area, level, goals_per_week
- language, theme
- created_at, updated_at

#### goals
- id (UUID, PK)
- user_id (FK → users)
- title
- due (ISO string)
- done (boolean)
- track_id (FK → tracks, nullable)
- recurring (enum)
- created_at, updated_at

#### tracks
- id (UUID, PK)
- title
- level (enum)
- duration_weeks
- skills_target (JSON array)

#### track_modules
- id (UUID, PK)
- track_id (FK → tracks)
- title
- lessons (JSON array)

#### courses
- id (UUID, PK)
- title
- provider, hours, badge

#### jobs
- id (UUID, PK)
- title
- company
- location, remote, seniority, url

## 🔌 APIs Externas

Esta versão inicial **não consome** APIs externas. Os dados de cursos e vagas são armazenados localmente.

### Possíveis Integrações Futuras:
- Udemy API (cursos)
- LinkedIn Jobs API (vagas)
- GitHub Jobs (vagas)

## 🐳 Docker

### Containers

1. **demo-app**
   - Imagem: Custom (Dockerfile)
   - Porta: 8080
   - Depende: mysql

2. **demo-mysql**
   - Imagem: mysql:8.0
   - Porta: 3306
   - Volume: mysql-data

### Network
- Nome: demo-network
- Driver: bridge

### Volumes
- mysql-data (persistência do banco)

## ⚡ Performance

### Otimizações Implementadas
- ✅ Connection pooling (HikariCP - padrão Spring Boot)
- ✅ JPA fetch strategies otimizadas
- ✅ Indexes automáticos (unique constraints)

### Possíveis Melhorias
- [ ] Redis para cache de JWT
- [ ] Paginação nos endpoints de listagem
- [ ] Query optimization (N+1 prevention)
- [ ] Database connection pooling tuning

## 🧪 Testes

### Estrutura (para implementação futura)
```
src/test/java/
├── integration/        # Testes de integração
├── unit/              # Testes unitários
└── e2e/               # Testes end-to-end
```

## 📊 Monitoramento

### Logs
- Framework: Logback (padrão Spring Boot)
- Nível: INFO
- Output: Console (Docker logs)

### Métricas (para implementação futura)
- Spring Boot Actuator
- Prometheus
- Grafana

## 🚀 Deploy

### Ambientes

**Desenvolvimento (atual)**
- Docker Compose local
- MySQL local

**Produção (sugestões)**
- Kubernetes / AWS ECS / Azure Container Instances
- Amazon RDS / Azure Database for MySQL
- Load Balancer
- SSL/TLS terminado

### Variáveis de Ambiente

```env
SPRING_DATASOURCE_URL
SPRING_DATASOURCE_USERNAME
SPRING_DATASOURCE_PASSWORD
JWT_SECRET (usar em produção)
SERVER_PORT
```

## 📈 Escalabilidade

### Stateless Design
✅ A aplicação é stateless - todas as informações estão no JWT
✅ Permite múltiplas instâncias sem session sharing

### Banco de Dados
- Connection pooling configurado
- Ready para read replicas
- Índices nas foreign keys

### Horizontal Scaling
```
                    ┌─────────┐
                    │  Load   │
                    │ Balancer│
                    └────┬────┘
                         │
          ┌──────────────┼──────────────┐
          │              │              │
      ┌───▼───┐      ┌───▼───┐     ┌───▼───┐
      │ App 1 │      │ App 2 │     │ App N │
      └───┬───┘      └───┬───┘     └───┬───┘
          │              │              │
          └──────────────┼──────────────┘
                         │
                    ┌────▼────┐
                    │  MySQL  │
                    │ Primary │
                    └─────────┘
```
