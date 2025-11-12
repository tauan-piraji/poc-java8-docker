<div align="center">

# 🚀 User Management API

BackEnd da Poc Postgres_java_angular para orquestração de cliente(Criação, busca e exclusão)

<img src="https://img.shields.io/badge/Java-8-orange?logo=java" alt="Java 8 Badge" /> 
<img src="https://img.shields.io/badge/SpringBoot-2.5.4-green?logo=springboot" alt="Spring Boot 2.5.4 Badge" /> 
<img src="https://img.shields.io/badge/SpringSecurity-Integrado-red?logo=springsecurity" alt="Spring Security Badge" /> 
<img src="https://img.shields.io/badge/JJWT-0.11.5-blue?logo=jsonwebtokens" alt="JJWT 0.11.5 Badge" />
<img src="https://img.shields.io/badge/Springdoc-1.7.0-purple?logo=swagger" alt="Springdoc 1.7.0 Badge" /> 
<img src="https://img.shields.io/badge/PostgreSQL-Integrado-blue?logo=postgresql" alt="PostgreSQL Badge" /> 
<img src="https://img.shields.io/badge/Versão-0.0.1--SNAPSHOT-yellow" alt="Versão 0.0.1-SNAPSHOT Badge" />

</div>

---

## 📚 Sobre o Projeto

O **Postgres java angular** é uma aplicação Java Spring Boot que atua como um BackEnd.
Seu principal objetivo é demostar os conceitos e boas praticas conhecidos pelo DEV Tauan Oliveira.

Este serviço é projetado para:

- Gerenciar perfil de usuario(ADMIN, USER).
- Transformar dados entre entity e DTOs.
- Lidar com operações de forma segura e rastreável.

---

## ✅ Funcionalidades

- ✔️ **Busca de Usúarios:** Realiza a busca de todos os usuarios e usuarios especificos por ID
- ✔️ **Criação de Usúarios** Criação de usuario.
- ✔️ **Exclusão de Usúarios** Delete do usúario por ID

---

## 🗂️ Estrutura de Diretórios

```
post-java-ang/
├── business/               # Lógica de negócio
├── client/                 # Clientes Feign para consumo de APIs externas
├── config/                 # Configurações da aplicação Spring
│   ├── security/           # Configurações de segurança (JWT, Spring Security)
├── controller/             # Endpoints REST da API
├── domain/                 # Domínio e modelos da aplicação
│   ├── dto/                # Objetos de Transferência de Dados
│   ├── entity/             # Entidades JPA (persistência)
│   ├── enums/              # Enumeradores do sistema
│   └── valueObject/        # Value Objects para domínio rico
├── exception/              # Exceções customizadas e handler global
├── filter/                 # Filtros HTTP customizados (ex: JwtAuthenticationFilter)
├── interceptor/            # Interceptadores de requisições (ex: CorrelationIdInterceptor)
├── mapper/                 # Mapeamento entre DTOs e Entidades
├── repository/             # Interfaces de acesso a dados (Spring Data JPA)
├── service/                # Lógica de negócio e regras da aplicação
└── util/                   # Classes utilitárias diversas (ex: JwtUtil, CorrelationIdContext)
```

> **Nota sobre `mapper/`:**  
> Embora inicialmente omitida, a pasta `mapper` é crucial para a transformação de dados entre DTOs de diferentes sistemas,
>  garantindo a separação de responsabilidades e a clareza do código.

---

## ⚙️ Como adicionar novas Integrações / Eventos de Negócio

1. **Defina os DTOs:**  
   Crie ou adapte entidades em `domain/entity` para os dados de entrada (Banco) e DTOs em `domain/dto` (para o front).

2. **Atualize/Crie repositorys:**  
   Em `repository`, adicione ou modifique repositories responsaveis por comunicação com o banco de dados.

3. **Desenvolva o Serviço:**  
   Em `service/`, crie ou estenda um serviço para orquestrar a lógica da aplicação (processar dados).

4. **Desenvolva o business:**  
   Em `business/`, crie ou estenda um serviço para orquestrar a lógica da negocio (chamar clientes, aplicar mapeamentos).

5. **Exponha o Endpoint:**  
   Em `controller/`, crie um novo endpoint REST para disparar ou receber o evento de negócio.

---

## 🐳 Executando com Docker

### 🔨 Build da imagem

```bash
docker build -t business-events-processor .
```

### ▶️ Executar container

```bash
docker run -p 8083:8083 --name business-events-processor business-events-processor
```

---

## 🧼 Padrões e Convenções

- Todas as mensagens de erro são retornadas em **postugués**.
- Arquitetura monolítica modular com separação clara de responsabilidades.
- Comunicação com sistemas externos via **Feign Clients**.(Não aplicado)
- Autenticação e Autorização via **JWT** (JSON Web Tokens), com o serviço atuando como Resource Server.
- Exceções são tratadas globalmente com `@ControllerAdvice` e DTO `ErrorResponse`.
- Toda requisição é rastreada com **x-correlation-uuid** para depuração.
- Uso de **Lombok** para reduzir boilerplate.
- Uso de **Maven** como gerenciador de dependências.

---

## 🧪 Versão Inicial

- **Versão:** 1.0.0
- **Funcionalidade inicial:** Exportação, criação e exclusão de usúario

---

## 👨‍💻 Autor

Desenvolvido por **[Tauan Oliveira]**
