# My-Fest-Web-Api
![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4.2-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)

Esta é uma API RESTful desenvolvida com **Java 21** e **Spring Boot 3.4.2**, focada no gerenciamento de usuários e na demonstração de padrões arquiteturais sólidos, como tratamento global de exceções e documentação automatizada.

## 🚀 Tecnologias Utilizadas

* **Java 21**: Versão da linguagem utilizada para o desenvolvimento.
* **Spring Boot 3.4.2**: Framework base para a construção da aplicação.
* **Springdoc OpenAPI (Swagger)**: Utilizado para a documentação interativa dos endpoints.
* **Maven**: Ferramenta de automação de build e gerenciamento de dependências.

## 🏗️ Arquitetura do Projeto

A aplicação segue uma divisão de responsabilidades clara entre seus pacotes:

* **Controller**: Camada de entrada que expõe os endpoints HTTP (`UsusarioController`, `WelcomeController`).
* **Model**: Representação da entidade de negócio `Usuario`.
* **Repository**: Responsável pelo acesso aos dados e validações de integridade, como a obrigatoriedade de campos.
* **Handler**: Gerenciamento centralizado de erros através de um `GlobalExceptionHandler`, garantindo respostas padronizadas.
* **Doc**: Configuração personalizada para a interface do Swagger.

## 🛠️ Funcionalidades

* **CRUD de Usuários**: Suporte a operações de listagem, consulta por nome, criação, atualização e exclusão.
* **Validação de Regras de Negócio**: Lançamento de exceções customizadas (`BusinessException`, `CampoObrigatorioException`) quando campos essenciais não são fornecidos.
* **Documentação Automática**: Interface interativa para explorar e testar a API em tempo real.

## 📋 Como Executar

### Pré-requisitos
* Java JDK 21.
* Maven 3.9.x (ou uso do `mvnw` incluso).

### Execução
1.  **Clonar o repositório**:
    ```bash
    git clone [https://github.com/danielvic25/api-springboot.git](https://github.com/danielvic25/api-springboot.git)
    cd api-springboot
    ```
2.  **Compilar e Rodar**:
    ```bash
    ./mvnw spring-boot:run
    ```
3.  **Acessar a API**:
    * A aplicação estará disponível em: `http://localhost:8080/`.

## 📖 Documentação da API

Com a aplicação em execução, a documentação Swagger pode ser acessada em:
`http://localhost:8080/swagger-ui.html`

## 🛡️ Tratamento de Erros

A API utiliza o objeto `ResponseError` para retornar falhas de forma padronizada:
```json
{
  "timestamp": "2026-02-12T...",
  "status": "error",
  "statusCode": 409,
  "error": "O campo login é obrigatorio"
}
