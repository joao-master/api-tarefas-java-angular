# Tarefas — Java + Angular

Lista de tarefas com API em Java (Spring Boot), tela em Angular e banco PostgreSQL rodando no Docker: criar, listar, concluir, reabrir e apagar.

![Tela do projeto](preview.png)

Fiz esse projeto para estudar Java e Angular, que são novos para mim. Eu já tinha feito uma API de tarefas em C# e um painel em React; aqui a ideia é a mesma, mudando a tecnologia para aprender como cada uma trabalha. O código está comentado em português para eu conseguir reler e entender parte a parte.

## O que precisa instalar

- **Java 17 ou mais novo** (JDK). Confira com `java -version`.
- **Maven**, para rodar o backend. Confira com `mvn -version`.
- **Node 20.19 ou mais novo** (ou 22.12+), para o front. Confira com `node --version`.
- **Docker**, para o banco PostgreSQL. Confira com `docker --version`.

No Mac, com Homebrew: `brew install openjdk@17 maven` e `brew install --cask docker` (e o Node, se ainda não tiver).

## Como rodar

São três partes: banco, backend e front.

Banco PostgreSQL no Docker (porta 5432), na raiz do projeto:

```bash
docker compose up -d
```

Backend (porta 8080):

```bash
cd backend
mvn spring-boot:run
```

Front (porta 4200):

```bash
cd frontend
npm install
npm start
```

Depois abra http://localhost:4200.

O banco é o PostgreSQL 16 rodando num container Docker, com os dados guardados num volume: as tarefas continuam lá mesmo parando a API. A conexão pode ser trocada por variáveis de ambiente (`DB_URL`, `DB_USER`, `DB_PASSWORD`); sem elas, usa os valores de estudo do `application.properties`.

Para rodar os testes do backend:

```bash
cd backend
mvn test
```

Os testes usam o banco H2 em memória, então não precisam do Docker ligado.

## Rotas da API

- `GET /tarefas` — lista todas
- `GET /tarefas/{id}` — uma tarefa (404 se não existir)
- `POST /tarefas` — cria, com `{ "titulo": "...", "descricao": "..." }` (título vazio retorna 400)
- `PUT /tarefas/{id}` — atualiza título, descrição e `concluida`
- `DELETE /tarefas/{id}` — apaga (404 se não existir)

## Como o código está organizado

Backend (`backend/`, Spring Boot 3.3.5, Java 17):

- `pom.xml` — versão do Java, do Spring e as bibliotecas. É o `package.json` do Java.
- `src/main/java/com/joaobastos/tarefas/TarefasApplication.java` — ponto de entrada.
- `.../model/Tarefa.java` — a tarefa. A classe vira a tabela no banco.
- `.../repository/TarefaRepository.java` — acesso ao banco, com os métodos prontos do Spring Data JPA.
- `.../controller/TarefaController.java` — as rotas `/tarefas`.
- `src/main/resources/application.properties` — porta e conexão com o PostgreSQL.
- `src/test/java/.../TarefaControllerTest.java` — testes das rotas.

Front (`frontend/`, Angular 20):

- `src/app/app.component.ts` / `.html` / `.css` — a tela: lógica, HTML e visual.
- `src/app/tarefa.service.ts` — toda a conversa com a API, separada da tela.
- `src/app/tarefa.model.ts` — o formato da tarefa em TypeScript.
- `src/app/app.config.ts` — configuração geral (libera as chamadas HTTP).
- `src/environments/environment.ts` — endereço da API.
- `src/main.ts` — ponto de entrada.

Raiz do projeto:

- `docker-compose.yml` — sobe o PostgreSQL com um comando só.

## O que eu aprendo com esse projeto

- Como uma API Spring Boot se organiza em controller, repository e model.
- Validação de campos com anotações (`@NotBlank`) e respostas 201, 204, 400 e 404.
- JPA criando a tabela a partir da classe, sem escrever SQL no básico.
- CORS: por que o navegador bloqueia front e API em portas diferentes e como liberar.
- Componente standalone no Angular, ligação de formulário com `[(ngModel)]`, repetição com `*ngFor` e condição com `*ngIf`.
- Service no Angular chamando a API com HttpClient e recebendo a resposta com `subscribe`.
- Docker na prática: subir um PostgreSQL num container, com volume para os dados não sumirem, e ligar a API nele trocando só a configuração.
- Resolver porta ocupada no Mac: achar o processo com `lsof -i:8080` e encerrar com `kill`.

## Próximos passos que quero fazer

- Adicionar busca e filtro na tela, igual ao painel em React.
- Editar o título de uma tarefa que já existe.
- Colocar o backend também num container Docker, junto do banco.
