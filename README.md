# Sistema de Gerenciamento de Estoque e Produtos

Sistema distribuído baseado em arquitetura de microsserviços desenvolvido com **Java 21** e **Spring Boot / Spring Cloud** para controle de estoque e cadastro de produtos com baixa automática.

---

## Arquitetura do Projeto

O projeto é dividido em quatro módulos principais:

| Módulo | Porta | Descrição |
| :--- | :--- | :--- |
| **`service-registry`** | `8081` | Servidor **Netflix Eureka** responsável pelo registro e descoberta dinâmica dos microsserviços. |
| **`api-gateway`** | `8090` | **Spring Cloud Gateway (WebFlux)** atuando como ponto único de entrada e roteamento para os serviços internos. |
| **`estoque`** | Dinâmica (`0`) | Microsserviço responsável pelo controle de itens disponíveis no estoque, entradas e baixas de quantidade. |
| **`produto`** | Dinâmica (`0`) | Microsserviço responsável pelo gerenciamento de produtos, comunicando-se com o serviço de `estoque` via **OpenFeign** para validar e abater quantidades. |

---

## Tecnologias Utilizadas

* **Linguagem:** Java 21
* **Frameworks:** Spring Boot 4.2.0, Spring Cloud 2026.0.0
* **Comunicação & Roteamento:** Spring Cloud Gateway, Spring Cloud OpenFeign, Netflix Eureka
* **Persistência:** Spring Data JPA / Hibernate
* **Banco de Dados:** PostgreSQL
* **Validação:** Jakarta Validation
* **Build:** Apache Maven

---

## Pré-requisitos

* **JDK 21** ou superior instalado
* **Maven 3.10+** (ou uso do wrapper `./mvnw` incluído em cada módulo)
* **PostgreSQL** em execução na porta `5432` com um banco de dados chamado `teste_microsservicos`

---

## Configuração do Banco de Dados

Os microsserviços `estoque` e `produto` conectam-se ao PostgreSQL utilizando as seguintes propriedades padrão (`application.properties`):

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/teste_microsservicos
spring.datasource.username=postgres
spring.datasource.password=${DB_PASSWORD:postgres}
spring.jpa.hibernate.ddl-auto=update
