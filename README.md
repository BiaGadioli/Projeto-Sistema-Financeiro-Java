# 💰 Sistema Financeiro — API REST

API REST desenvolvida em Java com Spring Boot para gerenciamento de informações financeiras, como pessoas, categorias e lançamentos de receitas e despesas.

Este projeto foi desenvolvido como parte de um **trabalho extensionista da faculdade**, com o objetivo de aplicar conhecimentos de desenvolvimento de software na construção de uma solução para organização e gerenciamento de informações financeiras.

## 🎯 Objetivo do Projeto

Desenvolver uma API que permita realizar o gerenciamento de dados financeiros de maneira organizada, facilitando o cadastro e o acompanhamento de pessoas, categorias e lançamentos.

A aplicação busca colocar em prática conceitos de programação, desenvolvimento de APIs REST, persistência de dados e organização de aplicações back-end.

## 🚀 Funcionalidades

### 👤 Gerenciamento de Pessoas
- Cadastrar pessoas.
- Listar pessoas com paginação.
- Consultar uma pessoa pelo código.
- Atualizar informações de uma pessoa.
- Excluir uma pessoa.

### 📂 Gerenciamento de Categorias
- Cadastrar categorias.
- Listar categorias com paginação.
- Consultar uma categoria pelo código.
- Atualizar categorias.
- Excluir categorias.

### 💳 Gerenciamento de Lançamentos
- Cadastrar lançamentos financeiros.
- Listar lançamentos com paginação.
- Consultar um lançamento pelo código.
- Atualizar informações de lançamentos.
- Excluir lançamentos.
- Classificar lançamentos como receita ou despesa.
- Relacionar lançamentos com pessoas e categorias.

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem de programação |
| Spring Boot 3.5.7 | Desenvolvimento da API |
| Spring Web | Criação dos endpoints REST |
| Spring Data JPA | Persistência e acesso aos dados |
| Hibernate | Mapeamento objeto-relacional |
| MySQL | Banco de dados |
| Flyway | Gerenciamento de migrações do banco |
| Jakarta Validation | Validação de dados |
| Lombok | Redução de código repetitivo |
| Maven | Gerenciamento de dependências |

## 🏗️ Estrutura do Projeto

O projeto segue uma organização por pacotes, separando as responsabilidades da aplicação.

```text
api/
└── api/
    └── src/
        └── main/
            ├── java/
            │   └── sistema/
            │       └── financeiro/
            │           └── api/
            │               ├── categoria/
            │               ├── controller/
            │               ├── exception/
            │               ├── lancamento/
            │               ├── pessoa/
            │               ├── repository/
            │               └── ApiApplication.java
            │
            └── resources/
                └── application.properties
```

### Organização dos pacotes

- **categoria:** entidade e dados relacionados às categorias financeiras.
- **controller:** recebe e gerencia as requisições HTTP.
- **exception:** pacote destinado ao tratamento de exceções.
- **lancamento:** entidades e dados dos lançamentos financeiros.
- **pessoa:** entidades e dados relacionados às pessoas.
- **repository:** interfaces responsáveis pelo acesso ao banco de dados.

## ⚙️ Como Executar o Projeto

### 1. Pré-requisitos

Antes de executar a aplicação, é necessário ter instalado:

- Java JDK 21.
- Maven.
- MySQL Server.
- Uma IDE, como IntelliJ IDEA ou Eclipse.

### 2. Clonar o repositório

```bash
git clone https://github.com/BiaGadioli/Projeto-Sistema-Financeiro-Java.git
```

### 3. Acessar a pasta da aplicação

```bash
cd Projeto-Sistema-Financeiro-Java/api/api
```

### 4. Configurar o banco de dados

Crie um banco de dados MySQL com o nome:

```sql
CREATE DATABASE sistema_financeiro;
```

Configure as credenciais de acesso ao banco no arquivo `src/main/resources/application.properties`, utilizando variáveis de ambiente para proteger usuário e senha.

### 5. Executar a aplicação

Com as configurações realizadas, execute:

```bash
mvn spring-boot:run
```

A API estará disponível em:

```text
http://localhost:8080
```

## 🔗 Endpoints da API

A aplicação disponibiliza endpoints para gerenciamento de pessoas, categorias e lançamentos.

| Método HTTP | Endpoint | Funcionalidade |
|---|---|---|
| POST | `/pessoa` | Cadastrar pessoa |
| GET | `/pessoa` | Listar pessoas |
| GET | `/pessoa/{codigo}` | Consultar pessoa |
| PUT | `/pessoa/{codigo}` | Atualizar pessoa |
| DELETE | `/pessoa/{codigo}` | Excluir pessoa |
| POST | `/categoria` | Cadastrar categoria |
| GET | `/categoria` | Listar categorias |
| GET | `/categoria/{codigo}` | Consultar categoria |
| PUT | `/categoria/{codigo}` | Atualizar categoria |
| DELETE | `/categoria/{codigo}` | Excluir categoria |
| POST | `/lancamentos` | Cadastrar lançamento |
| GET | `/lancamentos` | Listar lançamentos |
| GET | `/lancamentos/{codigo}` | Consultar lançamento |
| PUT | `/lancamentos/{codigo}` | Atualizar lançamento |
| DELETE | `/lancamentos/{codigo}` | Excluir lançamento |

As requisições utilizam o formato JSON para envio e recebimento de informações.

## 📚 Aprendizados

O desenvolvimento deste projeto proporcionou a aplicação prática de conhecimentos relacionados a:

- Programação orientada a objetos com Java.
- Desenvolvimento de APIs REST.
- Organização de aplicações back-end.
- Integração com banco de dados MySQL.
- Operações CRUD (Create, Read, Update e Delete).
- Utilização do Spring Boot e Spring Data JPA.
- Validação de dados e tratamento de requisições.
- Relacionamento entre entidades.

## 🎓 Projeto Extensionista

Este projeto faz parte das atividades de extensão universitária, buscando aproximar os conhecimentos adquiridos durante a graduação de aplicações práticas.

Através do desenvolvimento da API, foi possível trabalhar com ferramentas e tecnologias utilizadas no mercado de desenvolvimento de software, construindo uma solução voltada ao gerenciamento de informações financeiras.

## 👩‍💻 Desenvolvedora

**Beatriz Gadioli**

Estudante de Ciência da Computação.

GitHub: [@BiaGadioli](https://github.com/BiaGadioli)

---

Desenvolvido como parte de um projeto extensionista acadêmico.
:::
