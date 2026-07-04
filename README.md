# SIGE v2.0

## Visão geral

SIGE v2.0 é um sistema de linha de comando para gestão de eventos em Java. O projeto permite cadastrar participantes, gerenciar eventos, realizar inscrições, validar ingressos e gerar relatórios administrativos.

## Funcionalidades

- Cadastro de participantes
- Login de administrador e organizador
- Criação, edição e exclusão de eventos
- Consulta de eventos disponíveis
- Realização e cancelamento de inscrições
- Emissão e validação de ingressos
- Relatórios de participantes, financeiro e eventos
- Gerenciamento de inscritos em cada evento

## Estrutura do projeto

- `src/Main.java` – interface de linha de comando e fluxo principal do programa
- `src/service/SistemaEventos.java` – lógica de negócio principal
- `src/service/Relatorio.java` – geração de relatórios
- `src/model/` – modelos de domínio como `Evento`, `Participante`, `Usuario`, `Ingresso`, `LocalEvento`, `Workshop`, `Palestra` e `Feira`
- `src/estrutura/ListaGenerica.java` – implementação de lista genérica usada internamente
- `src/exception/` – exceções específicas do sistema

## Dados iniciais

O sistema já inicializa com:

- Administrador padrão
  - login: `admin`
  - senha: `admin123`

- Organizador de exemplo
  - login: `joao`
  - senha: `joao123`

- Eventos de demonstração cadastrados

## Como compilar e executar

Abra o terminal na raiz do projeto e execute:

```bash
mkdir -p out
find src -name "*.java" > sources.txt
javac -d out @sources.txt
java -cp out Main
```

Se preferir, use um único comando:

```bash
mkdir -p out && find src -name "*.java" > sources.txt && javac -d out @sources.txt && java -cp out Main
```

## Requisitos

- Java 8 ou superior

## Uso

1. Execute o programa.
2. Utilize o menu principal para cadastrar participantes, consultar eventos ou fazer login.
3. Após login como administrador ou organizador, acesse o menu administrativo para criar eventos, cadastrar organizadores e gerar relatórios.

## Observações

- O sistema usa apenas coleções internas em memória e não realiza persistência em banco de dados.
- Ao encerrar a execução, todos os dados são perdidos, exceto os valores carregados na inicialização.

## Nova camada Spring Boot + API REST

Foi adicionada uma implementação em Spring Boot para transformar o SIGE em uma API REST com persistência em banco SQL.

- Pasta: `springboot/`
- Banco de dados: H2 em memória para desenvolvimento, com opção para PostgreSQL via Docker
- Recursos principais:
  - entidades JPA para usuários, eventos, participantes e ingressos
  - repositórios Spring Data JPA
  - controller REST com endpoints de autenticação, CRUD e emissão/validação de ingressos
  - tratamento de erros em formato JSON

### Como executar

```bash
cd springboot
mvn spring-boot:run
```

### Endpoints principais

- Health: `GET /api/health`
- Eventos: `GET /api/eventos`, `POST /api/eventos`, `GET /api/eventos/{id}`, `PUT /api/eventos/{id}`, `DELETE /api/eventos/{id}`
- Participantes: `GET /api/participantes`, `POST /api/participantes`, `GET /api/participantes/{id}`, `PUT /api/participantes/{id}`
- Ingressos: `GET /api/ingressos`, `POST /api/ingressos`, `GET /api/ingressos/{codigo}`, `POST /api/ingressos/validar`
- Login: `POST /api/login?login=admin&senha=admin123`

### Exemplos com curl

```bash
curl http://localhost:8080/api/health
curl http://localhost:8080/api/eventos
curl -X POST http://localhost:8080/api/participantes \
  -H "Content-Type: application/json" \
  -d '{"nome":"Maria","cpf":"222.222.222-22","email":"maria@email.com"}'
```

### Banco PostgreSQL com Docker

```bash
cd springboot
docker-compose up -d
DB_URL=jdbc:postgresql://localhost:5432/sige DB_DRIVER=org.postgresql.Driver DB_USERNAME=sige DB_PASSWORD=sige123 mvn spring-boot:run
```

Depois, acesse:

- http://localhost:8080/api/health
- http://localhost:8080/h2-console

