# ForumHub API

![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3-brightgreen)
![Maven](https://img.shields.io/badge/Maven-4.0.0-red)

API REST para uma plataforma de fórum de discussão, desenvolvida como parte do programa de formação ONE (Oracle Next Education) em parceria com a Alura.

## 🚀 Funcionalidades

- **Autenticação:** Sistema de login com autenticação baseada em JSON Web Tokens (JWT).
- **Tópicos:** Operações CRUD completas (Criar, Ler, Atualizar, Deletar) para os tópicos do fórum.
- **Comentários:** Operações CRUD para os comentários associados aos tópicos.
- **Validações:** Validações de dados de entrada em todas as operações de criação e atualização.
- **Migrações:** Controle de versionamento do banco de dados utilizando Flyway.

## 🛠️ Tecnologias Utilizadas

- **Java 17:** Versão LTS do Java.
- **Spring Boot 3:** Framework principal para a construção da aplicação.
- **Spring Security:** Para a implementação da autenticação e autorização com JWT.
- **JPA / Hibernate:** Para o mapeamento objeto-relacional e persistência de dados.
- **MySQL:** Banco de dados relacional para armazenamento das informações.
- **Flyway:** Ferramenta para gerenciamento de migrações do banco de dados.
- **Lombok:** Para reduzir código boilerplate (getters, setters, construtores).
- **Maven:** Gerenciador de dependências e build do projeto.

## ⚙️ Configuração e Instalação

1.  **Clone o repositório:**
    ```bash
    git clone https://github.com/seu-usuario/ForumHub.git
    ```

2.  **Configure o Banco de Dados:**
    - Abra o arquivo `src/main/resources/application.properties`.
    - Altere as propriedades `spring.datasource.url`, `spring.datasource.username` e `spring.datasource.password` com as credenciais do seu banco de dados MySQL local.

3.  **Compile o Projeto:**
    - Navegue até a pasta raiz do projeto e execute o seguinte comando para compilar e instalar as dependências:
    ```bash
    mvn clean install
    ```

4.  **Execute a Aplicação:**
    - Você pode executar a aplicação diretamente pela sua IDE (IntelliJ, Eclipse) ou via linha de comando:
    ```bash
    java -jar target/api-0.0.1-SNAPSHOT.jar
    ```

## 🔑 Token de Desenvolvimento

Para facilitar os testes em ambiente de desenvolvimento, a aplicação gera um token de acesso temporário (válido por 2 horas) sempre que é iniciada com o perfil `dev`.

**Como ativar:**
1.  Na sua IDE, na configuração de execução (Run Configuration), ative o perfil Spring `dev`.
2.  Certifique-se de que existe um usuário com o login `admin@example.com` no seu banco de dados.
3.  Ao iniciar a aplicação, o token JWT será impresso no console.

## Endpoints da API

Todos os endpoints protegidos requerem um cabeçalho de autorização: `Authorization: Bearer <seu_token_jwt>`

---

### Autenticação

- **`POST /auth`**
  - Realiza o login.
  - **Corpo da Requisição:**
    ```json
    {
      "login": "seu_email@example.com",
      "senha": "sua_senha"
    }
    ```
  - **Resposta de Sucesso (200 OK):**
    ```json
    {
      "token": "seu_token_jwt_aqui"
    }
    ```

---

### Tópicos

- **`GET /topicos`**
  - Lista todos os tópicos de forma paginada.

- **`GET /topicos/{id}`**
  - Detalha um tópico específico.

- **`POST /topicos`**
  - Cria um novo tópico.
  - **Corpo da Requisição:**
    ```json
    {
      "titulo": "Dúvida sobre Spring Boot",
      "mensagem": "Como configuro um novo bean?",
      "curso": "Spring Boot"
    }
    ```

- **`PUT /topicos/{id}`**
  - Atualiza um tópico existente.

- **`DELETE /topicos/{id}`**
  - Deleta um tópico.

---

### Comentários

- **`POST /comentarios`**
  - Adiciona um novo comentário a um tópico.
  - **Corpo da Requisição:**
    ```json
    {
      "topicoId": 1,
      "texto": "Ótima pergunta! Também quero saber."
    }
    ```
