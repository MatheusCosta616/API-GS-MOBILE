# 📚 Índice de Documentação

Bem-vindo à documentação da API Demo! Use este índice para navegar rapidamente pelos arquivos.

## 🚀 Começando

1. **[QUICKSTART.md](QUICKSTART.md)** ⭐ COMECE AQUI!
   - Comandos básicos para rodar a aplicação
   - Exemplos rápidos de uso
   - Troubleshooting comum

2. **[README.md](README.md)** 📖 Documentação Completa
   - Visão geral do projeto
   - Tecnologias utilizadas
   - Todos os endpoints da API
   - Exemplos detalhados

## 🧪 Testando

3. **[TESTING.md](TESTING.md)** 🧪 Guia de Testes
   - Exemplos para PowerShell
   - Exemplos para curl (CMD)
   - Fluxo completo de testes
   - Scripts automatizados

4. **[api-tests.http](api-tests.http)** 🌐 Requisições HTTP
   - Arquivo para REST Client (VS Code)
   - Exemplos prontos para copiar
   - Todas as rotas da API

5. **[test-api.ps1](test-api.ps1)** 🤖 Testes Automatizados
   - Script PowerShell
   - 13 testes automatizados
   - Relatório de resultados

## 🏗️ Arquitetura

6. **[ARCHITECTURE.md](ARCHITECTURE.md)** 🏛️ Arquitetura
   - Estrutura de pacotes
   - Fluxo de dados
   - Modelo de banco
   - Segurança e escalabilidade

7. **[SUMMARY.md](SUMMARY.md)** 📊 Resumo Executivo
   - Visão geral do projeto
   - Estatísticas
   - Features implementadas
   - Próximos passos

## 🐳 Docker

8. **[docker-compose.yml](docker-compose.yml)** 🐳 Orquestração
   - Configuração dos containers
   - Networks e volumes
   - Variáveis de ambiente

9. **[Dockerfile](Dockerfile)** 📦 Imagem da Aplicação
   - Multi-stage build
   - Otimizado para produção

## 🛠️ Scripts

10. **[run.ps1](run.ps1)** ⚙️ Script de Gerenciamento
    - Comandos simplificados
    - up, down, restart, logs, clean, build

## 📂 Estrutura de Arquivos

```
demo/
│
├── 📚 DOCUMENTAÇÃO
│   ├── INDEX.md (você está aqui!)
│   ├── QUICKSTART.md ⭐ Início rápido
│   ├── README.md 📖 Documentação completa
│   ├── TESTING.md 🧪 Guia de testes
│   ├── ARCHITECTURE.md 🏛️ Arquitetura
│   └── SUMMARY.md 📊 Resumo
│
├── 🧪 TESTES
│   ├── api-tests.http
│   └── test-api.ps1
│
├── 🐳 DOCKER
│   ├── docker-compose.yml
│   ├── Dockerfile
│   └── .dockerignore
│
├── 🛠️ SCRIPTS
│   └── run.ps1
│
├── ☕ CÓDIGO JAVA
│   ├── pom.xml
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/example/demo/
│           │       ├── config/      (3 arquivos)
│           │       ├── controller/  (5 arquivos)
│           │       ├── dto/         (10 arquivos)
│           │       ├── enums/       (5 arquivos)
│           │       ├── model/       (6 arquivos)
│           │       ├── repository/  (5 arquivos)
│           │       ├── service/     (6 arquivos)
│           │       └── DemoApplication.java
│           │
│           └── resources/
│               └── application.properties
│
└── 📦 BUILD
    └── target/ (gerado após build)
```

## 🎯 Guias Rápidos por Tarefa

### "Quero rodar a aplicação"
→ Vá para [QUICKSTART.md](QUICKSTART.md)

### "Quero entender como a API funciona"
→ Vá para [README.md](README.md)

### "Quero testar todos os endpoints"
→ Vá para [TESTING.md](TESTING.md) ou use [api-tests.http](api-tests.http)

### "Quero entender a arquitetura"
→ Vá para [ARCHITECTURE.md](ARCHITECTURE.md)

### "Quero ver um resumo de tudo"
→ Vá para [SUMMARY.md](SUMMARY.md)

### "Preciso de ajuda com Docker"
→ Veja [docker-compose.yml](docker-compose.yml) e [QUICKSTART.md](QUICKSTART.md)

## 📞 Comandos Mais Usados

```powershell
# Iniciar aplicação
docker-compose up --build

# Ver logs
docker-compose logs -f app

# Parar aplicação
docker-compose down

# Rodar testes
.\test-api.ps1

# Script auxiliar
.\run.ps1 up|down|restart|logs|clean|build
```

## 🔗 Links Rápidos

### Depois de Iniciar a Aplicação

- **API Base**: http://localhost:8080
- **MySQL**: localhost:3306
  - User: `root`
  - Pass: `root123`
  - DB: `demoapp`

### Endpoints Principais

- `POST /auth/register` - Criar conta
- `POST /auth/login` - Fazer login
- `GET /goals` - Ver metas
- `GET /tracks` - Ver trilhas
- `GET /courses` - Ver cursos
- `GET /jobs` - Ver vagas

## 💡 Dicas

- 📖 Leia primeiro o [QUICKSTART.md](QUICKSTART.md)
- 🧪 Use [api-tests.http](api-tests.http) com REST Client no VS Code
- 🤖 Execute [test-api.ps1](test-api.ps1) para validar tudo
- 📊 Consulte [ARCHITECTURE.md](ARCHITECTURE.md) para entender o design
- 🐛 Em caso de problemas, veja troubleshooting no [QUICKSTART.md](QUICKSTART.md)

## 🎓 Recursos de Aprendizado

Este projeto demonstra:
- ✅ API REST com Spring Boot
- ✅ Autenticação JWT
- ✅ JPA/Hibernate
- ✅ Docker Compose
- ✅ Clean Architecture
- ✅ Boas práticas de código

## ✨ Próximos Passos

1. ✅ Ler o QUICKSTART
2. ✅ Rodar a aplicação
3. ✅ Testar os endpoints
4. ✅ Explorar o código
5. ✅ Entender a arquitetura
6. ✅ Customizar para suas necessidades!

---

**Boa codificação! 🚀**

Qualquer dúvida, consulte os arquivos de documentação listados acima.
