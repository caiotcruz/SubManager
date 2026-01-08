# 🚀 SubManager - API de Gestão de Assinaturas SaaS

![Java](https://img.shields.io/badge/Java-17-orange) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-3-green) ![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Docker-blue) ![JWT](https://img.shields.io/badge/Security-JWT-red) ![Swagger](https://img.shields.io/badge/Docs-Swagger-brightgreen)

> **SubManager** é uma API REST robusta para gerenciamento de assinaturas recorrentes (SaaS), desenvolvida com as melhores práticas de mercado: arquitetura em camadas, autenticação Stateless (JWT) e automação de tarefas.

---

## 🛠️ Tecnologias & Arquitetura

O projeto foi construído simulando um ambiente corporativo real, utilizando:

* **Spring Boot 3:** Framework principal.
* **Spring Security + Auth0 JWT:** Autenticação e Autorização Stateless.
* **Spring Data JPA:** Camada de persistência e ORM.
* **PostgreSQL (Docker):** Banco de dados relacional rodando em container.
* **Spring Scheduler:** Automação de tarefas (Cancelamento automático de assinaturas vencidas).
* **Bean Validation:** Tratamento de entradas inválidas e exceções customizadas (`@ControllerAdvice`).
* **OpenAPI (Swagger):** Documentação viva da API.

---

## 🧠 Fluxos Inteligentes (Regras de Negócio)

1.  **Assinatura Única:** O sistema impede que um usuário tenha duas assinaturas `ACTIVE` simultaneamente.
2.  **Robô de Cancelamento:** Um *Job* agendado roda a cada minuto (configurável) verificando assinaturas onde `endDate < agora` e atualiza o status para `INACTIVE` automaticamente.
3.  **Proteção de Dados:** Senhas são criptografadas com **BCrypt** antes de salvar no banco.

---

## ⚙️ Como Rodar o Projeto

### Pré-requisitos
* Java 17+
* Docker & Docker Compose
* Maven

### 1. Subir o Banco de Dados
Não é necessário instalar o PostgreSQL na máquina. Use o Docker:

```bash
docker-compose up -d `
```

### 2. Executar a Aplicação
```bash
mvn spring-boot:run
```

A aplicação iniciará na porta 8080.

### 3. Testar
* Acesse http://localhost:8080/swagger-ui.html.

* Crie um usuário em POST /users.

* Faça login em POST /auth/login para receber o Token.

* Clique no cadeado 🔓 "Authorize" e cole o token.

## 📂 Estrutura de Pacotes
src/main/java/com/caiotcruz/submanager  
├── controller   # Endpoints REST (A camada que "fala" com o mundo)  
├── service      # Regras de Negócio (A inteligência do sistema)  
├── repository   # Acesso a Dados (Queries JPA)  
├── model        # Entidades (Tabelas do Banco)  
├── dto          # Objetos de Transferência (Dados limpos p/ API)  
├── infra        # Configurações (Security, Swagger, Exception Handling)  
└── scheduler    # Tarefas Agendadas (Robôs)

## 📝 Autor
Caio Cruz

[GitHub](https://github.com/caiotcruz/)

Projeto desenvolvido para fins de estudo em Spring Boot e Arquitetura de Software.
