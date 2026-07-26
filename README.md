# 🚛 Guincho API

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Spring_Boot-3.3.2-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot">
  <img src="https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL">
  <img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/badge/Status-Conclu%C3%ADdo-success?style=for-the-badge" alt="Status">
</p>

<p align="center">
  API REST desenvolvida em Java com Spring Boot para simular o gerenciamento de solicitações
  de um serviço de guincho 24 horas (Help Veículos).
</p>

---

## 📑 Sumário

- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades](#-funcionalidades)
- [Tecnologias Utilizadas](#️-tecnologias-utilizadas)
- [Modelo de Dados](#-modelo-de-dados)
- [Arquitetura](#️-arquitetura)
- [Estrutura do Projeto](#-estrutura-do-projeto)
- [Pré-requisitos](#️-pré-requisitos)
- [Como Executar](#-como-executar)
- [Endpoints da API](#-endpoints-da-api)
- [Exemplo de Requisição](#-exemplo-de-requisição)
- [Coleção Postman](#-coleção-postman)
- [Melhorias Futuras](#-melhorias-futuras)
- [Autor](#-autor)
- [Licença](#-licença)

---

## 📖 Sobre o Projeto

A **Guincho API** é uma aplicação desenvolvida em **Java** com **Spring Boot**, criada para simular o backend de um sistema de guincho 24 horas.

O sistema permite registrar, consultar, atualizar e excluir **solicitações de guincho**, contendo dados como placa do veículo, cliente, contato, endereço e cidade de atendimento. Os dados são persistidos em um banco de dados **MySQL**, e a API expõe operações **CRUD** completas via REST.

Este projeto foi desenvolvido como atividade acadêmica para praticar desenvolvimento de APIs REST com Spring Boot, validação de dados com Bean Validation e persistência com Spring Data JPA.

---

## ✨ Funcionalidades

- 📝 Cadastro de solicitações de guincho
- 🔍 Listagem de todas as solicitações
- 🔎 Busca de solicitação por ID
- ✏️ Atualização de uma solicitação existente
- 🗑️ Exclusão de solicitação
- ✅ Validação dos dados de entrada com Bean Validation
- 💾 Persistência dos dados em banco MySQL
- 🌐 Suporte a CORS para consumo por aplicações front-end

---

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Função |
|---|---|
| **Java 17** | Linguagem principal do projeto |
| **Spring Boot 3.3.2** | Framework principal da aplicação |
| **Spring Web** | Construção da API REST |
| **Spring Data JPA** | Camada de persistência de dados |
| **Bean Validation** | Validação dos dados recebidos nas requisições |
| **MySQL** | Banco de dados relacional |
| **Lombok** | Redução de código repetitivo (getters, setters, builder) |
| **Maven** | Gerenciamento de dependências e build |

---

## 🗂️ Modelo de Dados

A entidade principal do sistema é a **solicitação de guincho** (`Guincho`), persistida na tabela `solicitacao`:

| Campo | Tipo | Tamanho máx. | Obrigatório |
|---|---|---|---|
| `id` | Long (auto gerado) | — | — |
| `placaVeiculo` | String | 10 | ✅ |
| `nomeCliente` | String | 120 | ✅ |
| `foneCelular` | String | 20 | ✅ |
| `endereco` | String | 200 | ✅ |
| `cidade` | String | 80 | ✅ |

Todos os campos são validados tanto na entidade quanto no DTO de entrada (`GuinchoRequest`), garantindo que nenhuma solicitação seja criada ou atualizada com dados em branco ou fora do tamanho permitido.

---

## 🏛️ Arquitetura

O projeto segue a arquitetura em camadas padrão do Spring Boot:

| Camada | Classe | Responsabilidade |
|---|---|---|
| **Controller** | `GuinchoController` | Expõe os endpoints REST em `/api/solicitacoes` |
| **Repository** | `GuinchoRepository` | Interface JPA para acesso ao banco de dados |
| **Entity** | `Guincho` | Representa a tabela `solicitacao` no banco |
| **DTO** | `GuinchoRequest` | Record utilizado para validar e receber dados de entrada |
| **Application** | `GuinchoApplication` | Classe principal que sobe a aplicação Spring Boot |

---

## 📂 Estrutura do Projeto

```text
guincho-api/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/guincho/
│       │       ├── Guincho.java              # Entidade JPA
│       │       ├── GuinchoApplication.java   # Classe principal
│       │       ├── GuinchoController.java    # Endpoints REST
│       │       ├── GuinchoRepository.java    # Repositório JPA
│       │       └── GuinchoRequest.java       # DTO de entrada (record)
│       │
│       └── resources/
│           └── application.properties
│
├── postman_collection.json
├── pom.xml
└── README.md
```

---

## ⚙️ Pré-requisitos

Antes de executar o projeto, certifique-se de possuir:

- Java JDK 17 ou superior
- Maven
- MySQL Server rodando localmente
- IntelliJ IDEA (recomendado) ou outra IDE compatível com Java

---

## 🚀 Como Executar

**1. Clone o repositório**
```bash
git clone https://github.com/juanoliveira0020/Guincho-API.git
```

**2. Entre na pasta do projeto**
```bash
cd Guincho-API/guincho-api/guincho-api
```

**3. Configure o banco de dados**

Por padrão, o projeto já está configurado em `src/main/resources/application.properties` para usar:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/guincho_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root
```

> ✅ O banco `guincho_db` é criado automaticamente na primeira execução, graças a `createDatabaseIfNotExist=true`. Ajuste usuário e senha conforme sua instalação do MySQL.

**4. Execute o projeto**

Pelo Maven:
```bash
mvn spring-boot:run
```

Ou, no IntelliJ IDEA, abra a pasta como projeto Maven e execute a classe:
```
GuinchoApplication.java
```

**5. Acesse a aplicação**

A API estará disponível em:
```
http://localhost:8080
```

> 💡 Se o Lombok apresentar erros no editor, instale o plugin **Lombok** na IDE (no IntelliJ: *File > Settings > Plugins > Lombok*) e habilite o **Annotation Processing**.

---

## 📌 Endpoints da API

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/api/solicitacoes` | Lista todas as solicitações de guincho |
| `GET` | `/api/solicitacoes/{id}` | Busca uma solicitação pelo ID |
| `POST` | `/api/solicitacoes` | Cria uma nova solicitação |
| `PUT` | `/api/solicitacoes/{id}` | Atualiza uma solicitação existente |
| `DELETE` | `/api/solicitacoes/{id}` | Remove uma solicitação pelo ID |

---

## 🧪 Exemplo de Requisição

**Criar uma solicitação** — `POST /api/solicitacoes`

```json
{
  "placaVeiculo": "ABC1234",
  "nomeCliente": "Maria da Silva",
  "foneCelular": "11988887777",
  "endereco": "Rua A, 123",
  "cidade": "São Paulo"
}
```

**Resposta** — `201 Created`

```json
{
  "id": 1,
  "placaVeiculo": "ABC1234",
  "nomeCliente": "Maria da Silva",
  "foneCelular": "11988887777",
  "endereco": "Rua A, 123",
  "cidade": "São Paulo"
}
```

> ⚠️ Se algum campo obrigatório estiver ausente ou em branco, a API retorna `400 Bad Request` devido à validação com Bean Validation.

---

## 📮 Coleção Postman

O repositório inclui uma coleção pronta para testes em `postman_collection.json`, com requisições para listar e criar solicitações. Basta importá-la no Postman e apontar para `http://localhost:8080`.

---

## 🚀 Melhorias Futuras

- [ ] Tratamento global de exceções (`@ControllerAdvice`)
- [ ] Documentação com Swagger/OpenAPI
- [ ] Paginação na listagem de solicitações
- [ ] Filtro por placa, cidade ou cliente
- [ ] Cadastro de status da solicitação (em andamento, concluída, cancelada)
- [ ] Cadastro de guinchos/motoristas disponíveis
- [ ] Autenticação e autorização
- [ ] Testes unitários e de integração
- [ ] Dockerização do projeto

---

## 👨‍💻 Autor

**Juan Oliveira**

[![GitHub](https://img.shields.io/badge/GitHub-juanoliveira0020-181717?style=flat&logo=github)](https://github.com/juanoliveira0020)

---

## 📄 Licença

Este projeto foi desenvolvido para fins acadêmicos e de aprendizado.

Sinta-se à vontade para utilizá-lo como referência para estudos sobre Java, Spring Boot, APIs REST e persistência com JPA.
