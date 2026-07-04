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

