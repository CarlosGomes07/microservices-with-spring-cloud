# 🚀 Microsserviços com Spring Cloud

[![Java](https://img.shields.io/badge/Java-25-blue.svg?style=flat-square&logo=java)](https://www.java.com)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.2-green.svg?style=flat-square&logo=spring)](https://spring.io/projects/spring-boot)
[![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2025.1.0-green.svg?style=flat-square&logo=spring)](https://spring.io/projects/spring-cloud)
[![Docker](https://img.shields.io/badge/Docker-Ready-blue.svg?style=flat-square&logo=docker)](https://www.docker.com)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg?style=flat-square)](LICENSE)

## 📋 Descrição

Projeto de **arquitetura de microsserviços** desenvolvido com **Spring Cloud**, demonstrando as melhores práticas para construção de sistemas distribuídos escaláveis. O projeto implementa padrões e componentes essenciais para microserviços, incluindo descoberta de serviços, configuração centralizada, comunicação inter-serviços e observabilidade.

---

## 🏗️ Arquitetura

```
┌─────────────────────────────────────────────────────────────┐
│                    Client / API Gateway                      │
└──────────────────┬──────────────────────────────────────────┘
                   │
        ┌──────────┼──────────┐
        │          │          │
        ▼          ▼          ▼
    ┌────────┐ ┌────────┐ ┌───────────┐
    │ Main   │ │Config  │ │ Eureka    │
    │Service │ │Server  │ │ Discovery │
    │:8888   │ │:8888   │ │ :8888     │
    └────────┘ └────────┘ └───────────┘
        │          │          │
        └──────────┼──────────┘
                   │
        ┌──────────┼──────────┐
        │          │          │
        ▼          ▼          ▼
    ┌──────────┐  ┌──────────┐
    │Tasks     │  │Notifi-   │
    │Service   │  │cation    │
    │:8081     │  │Service   │
    │ (JPA/H2) │  │:8082     │
    └──────────┘  └──────────┘
```

### Componentes Principais

| Serviço | Porta | Função | Descrição |
|---------|-------|--------|-----------|
| **Main Service** | 8888 | Config Server + Eureka Server | Servidor de configuração centralizada e registro de descoberta de serviços |
| **Tasks Service** | 8081 | Microsserviço de Tarefas | Gerenciamento de tarefas com persistência em banco H2 |
| **Notification Service** | 8082 | Microsserviço de Notificações | Serviço responsável por notificações e comunicação entre serviços |

---

## 🔧 Pré-requisitos

Antes de iniciar, certifique-se de ter instalado:

- **Java 25** ou superior
  ```bash
  java -version
  ```
- **Maven 3.9+** (ou usar o `mvnw` incluído)
  ```bash
  mvn -version
  ```
- **Docker & Docker Compose** (opcional, para containerização)
  ```bash
  docker --version
  docker-compose --version
  ```
- **Git** (para clonar repositórios de configuração)
  ```bash
  git --version
  ```

---

## 📁 Estrutura do Projeto

```
Microsserviços com Spring Cloud/
│
├── config-server/
│   ├── service-notification.properties
│   └── service-tasks.properties
│
├── service.main/
│   ├── docker-compose.yaml
│   └── service-main/
│       ├── src/
│       │   ├── main/
│       │   │   ├── java/com/carlos/service/main/
│       │   │   │   └── Application.java
│       │   │   └── resources/
│       │   │       └── application.properties
│       │   └── test/
│       ├── pom.xml
│       ├── Dockerfile
│       └── mvnw
│
├── service.notification/
│   └── service.notification/
│       ├── src/
│       │   ├── main/
│       │   │   ├── java/com/carlos/service/notification/
│       │   │   │   └── Application.java
│       │   │   └── resources/
│       │   │       └── application.properties
│       │   └── test/
│       ├── pom.xml
│       ├── Dockerfile
│       └── mvnw
│
├── service.one/
│   └── service.one/
│       ├── src/
│       │   ├── main/
│       │   │   ├── java/com/carlos/service/tasks/
│       │   │   │   └── Application.java
│       │   │   └── resources/
│       │   │       └── application.properties
│       │   └── test/
│       ├── pom.xml
│       ├── Dockerfile
│       └── mvnw
│
└── README.md
```

---

## 🚀 Como Começar

### 1️⃣ Instalação Local

#### Passo 1: Clonar o repositório
```bash
git clone <URL-DO-REPOSITORIO>
cd "Microsserviços com Spring Cloud"
```

#### Passo 2: Compilar os microsserviços

```bash
# Compilar Service Main
cd service.main/service-main
mvn clean install
cd ../..

# Compilar Notification Service
cd service.notification/service.notification
mvn clean install
cd ../..

# Compilar Tasks Service
cd service.one/service.one
mvn clean install
cd ../..
```

#### Passo 3: Iniciar os microsserviços

Abra **3 terminais** separados e execute cada comando:

**Terminal 1 - Main Service (Config Server + Eureka):**
```bash
cd service.main/service-main
mvn spring-boot:run
```

**Terminal 2 - Tasks Service:**
```bash
cd service.one/service.one
mvn spring-boot:run
```

**Terminal 3 - Notification Service:**
```bash
cd service.notification/service.notification
mvn spring-boot:run
```

---

### 2️⃣ Usando Docker Compose

#### Passo 1: Navegar até o diretório
```bash
cd service.main
```

#### Passo 2: Construir e iniciar os containers
```bash
docker-compose up --build
```

#### Passo 3: Verificar status
```bash
docker-compose ps
```

Para parar os serviços:
```bash
docker-compose down
```

---

## ⚙️ Configuração

### Configuração Centralizada (Config Server)

O **Main Service** atua como servidor de configuração, gerando arquivos de configuração dos repositórios Git configurados.

#### Propriedades Principais:

**Main Service** (`application.properties`):
```properties
spring.application.name=service.main
server.port=8888
spring.cloud.config.server.git.uri=https://github.com/CarlosGomes07/config-server.git
spring.cloud.config.server.git.clone-on-start=true
spring.cloud.config.server.git.search-paths=config

eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false
eureka.instance.hostname=localhost
eureka.server.enable-self-preservation=false

spring.cloud.config.server.prefix=/config
```

**Tasks Service** (`application.properties`):
```properties
spring.application.name=service-tasks
server.port=8081
spring.cloud.config.uri=http://localhost:8888/config
spring.config.import=configserver:http://localhost:8888/config

eureka.client.serviceUrl.defaultZone=http://localhost:8888/eureka
eureka.instance.ip-address=false
eureka.instance.hostname=localhost

spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
```

**Notification Service** (`application.properties`):
```properties
spring.application.name=service-notification
spring.port=8082
spring.cloud.config.uri=http://localhost:8888/config
spring.config.import=configserver:http://localhost:8888/config

eureka.client.serviceUrl.defaultZone=http://localhost:8888/eureka
eureka.instance.prefer-ip-address=false
eureka.instance.hostname=localhost
```

---

## 🔌 Endpoints e APIs

### Main Service (Config Server + Eureka)

| Endpoint | Método | Descrição |
|----------|--------|-----------|
| `/config/{service-name}/{profile}` | GET | Obter configurações de um serviço |
| `/eureka/apps` | GET | Listar todas as aplicações registradas |
| `/actuator/health` | GET | Status de saúde da aplicação |

**Exemplo:**
```bash
curl http://localhost:8888/config/service-notification/default
curl http://localhost:8888/eureka/apps
curl http://localhost:8888/actuator/health
```

---

### Tasks Service

| Endpoint | Método | Descrição |
|----------|--------|-----------|
| `/tasks` | GET | Listar todas as tarefas |
| `/tasks/{id}` | GET | Obter uma tarefa específica |
| `/tasks` | POST | Criar uma nova tarefa |
| `/tasks/{id}` | PUT | Atualizar uma tarefa |
| `/tasks/{id}` | DELETE | Deletar uma tarefa |
| `/h2-console` | GET | Console H2 Database |

**Exemplos:**
```bash
# Listar tarefas
curl http://localhost:8081/tasks

# Criar tarefa
curl -X POST http://localhost:8081/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Nova Tarefa","description":"Descrição"}'

# Acessar console H2
curl http://localhost:8081/h2-console
```

---

### Notification Service

| Endpoint | Método | Descrição |
|----------|--------|-----------|
| `/notifications` | GET | Listar todas as notificações |
| `/notifications` | POST | Enviar uma notificação |
| `/notifications/{id}` | GET | Obter uma notificação |

**Exemplos:**
```bash
# Listar notificações
curl http://localhost:8082/notifications

# Enviar notificação
curl -X POST http://localhost:8082/notifications \
  -H "Content-Type: application/json" \
  -d '{"title":"Notificação","message":"Mensagem"}'
```

---

## 🔍 Monitoramento e Saúde

### Eureka Dashboard

Acesse o dashboard do Eureka para visualizar os serviços registrados:

```
http://localhost:8888/eureka/web
```

### Health Checks

Verifique o status de saúde dos microsserviços:

```bash
# Main Service
curl http://localhost:8888/actuator/health

# Tasks Service
curl http://localhost:8081/actuator/health

# Notification Service
curl http://localhost:8082/actuator/health
```

### H2 Console

Acesse o banco de dados em memória H2 do Tasks Service:

```
http://localhost:8081/h2-console
```

**Credenciais:**
- **URL JDBC:** `jdbc:h2:mem:testdb`
- **User Name:** `sa`
- **Password:** (deixar em branco)

---

## 🛠️ Dependências Principais

### Spring Cloud
- **spring-cloud-config-server** - Servidor de configuração centralizada
- **spring-cloud-starter-config** - Cliente de configuração
- **spring-cloud-starter-netflix-eureka-server** - Servidor de descoberta
- **spring-cloud-starter-netflix-eureka-client** - Cliente de descoberta
- **spring-cloud-starter-openfeign** - Comunicação inter-serviços

### Spring Boot
- **spring-boot-starter-webmvc** - API REST
- **spring-boot-starter-data-jpa** - Persistência de dados (Tasks)

### Banco de Dados
- **H2 Database** - Banco de dados em memória para Tasks Service
- **Hibernate** - ORM para JPA

### Utilitários
- **Lombok** - Redução de código boilerplate
- **Maven** - Build tool

---

## 🐛 Troubleshooting

### Problema: Serviços não registram no Eureka

**Solução:**
1. Certifique-se de que o Main Service está rodando
2. Verifique se as portas estão corretas
3. Verifique o arquivo `application.properties` de cada serviço

### Problema: Config Server não carrega configurações

**Solução:**
1. Verifique se o repositório Git está acessível
2. Certifique-se de que os arquivos de propriedades existem
3. Reinicie o Config Server

### Problema: Porta já em uso

**Solução:**
```bash
# Windows
netstat -ano | findstr :8888
taskkill /PID <PID> /F

# Linux/Mac
lsof -i :8888
kill -9 <PID>
```

### Problema: Erro de compilação Maven

**Solução:**
```bash
# Limpar cache Maven
mvn clean
mvn install -DskipTests
```

---

## 📊 Tecnologias Utilizadas

| Tecnologia | Versão | Propósito |
|------------|--------|----------|
| Java | 25 | Linguagem de programação |
| Spring Boot | 4.0.2 | Framework web |
| Spring Cloud | 2025.1.0 | Microsserviços |
| Spring Cloud Config | Latest | Configuração centralizada |
| Netflix Eureka | Latest | Service discovery |
| Spring Cloud OpenFeign | Latest | Client HTTP |
| Hibernate | Latest | ORM |
| H2 Database | Latest | Banco de dados |
| Maven | 3.9+ | Build tool |
| Docker | Latest | Containerização |

---

## 📝 Padrões Implementados

✅ **Service Discovery** - Eureka para descoberta dinâmica de serviços  
✅ **Centralized Configuration** - Config Server para gerenciamento centralizado  
✅ **Microservices Communication** - OpenFeign para chamadas entre serviços  
✅ **API REST** - Endpoints padronizados  
✅ **Health Checks** - Monitoramento de saúde dos serviços  
✅ **Containerization** - Suporte a Docker  
✅ **Database Persistence** - H2 para persistência em memória  
✅ **ORM** - Hibernate com JPA  

---

## 🤝 Contribuindo

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

---

## 📄 Licença

Este projeto está licenciado sob a MIT License - veja o arquivo [LICENSE](LICENSE) para detalhes.

---

## 👤 Autor

**Carlos Gomes**

- GitHub: [@CarlosGomes07](https://github.com/CarlosGomes07)
- Email: [carlosgomes1999@hotmail.com]

---

## 📞 Suporte

Para questões, bugs ou sugestões, abra uma issue no repositório ou entre em contato diretamente.

---

## 🎓 Recursos Úteis

- [Spring Cloud Documentation](https://spring.io/projects/spring-cloud)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Netflix Eureka](https://github.com/Netflix/eureka)
- [Spring Cloud Config](https://cloud.spring.io/spring-cloud-config/)
- [Docker Documentation](https://docs.docker.com/)

---

**Última atualização:** Maio 2026  
**Status:** ✅ Em Desenvolvimento Ativo

---

> 💡 **Dica:** Para melhor entendimento da arquitetura de microsserviços, recomenda-se explorar os padrões de design e as práticas recomendadas em [microservices.io](https://microservices.io/)
