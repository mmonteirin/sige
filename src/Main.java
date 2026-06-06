import estrutura.ListaGenerica;
import exception.AutenticacaoException;
import exception.EventoLotadoException;
import exception.InscricaoDuplicadaException;
import model.*;
import service.SistemaEventos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final SistemaEventos sistema = new SistemaEventos();
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║  Bem-vindo ao SIGE v2.0                  ║");
        System.out.println("║  Sistema Integrado de Gestão de Eventos  ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println("  Conta admin padrão: login=admin / senha=admin123");
        System.out.println("  Conta organizador:  login=joao  / senha=joao123");

        boolean running = true;
        while (running) {
            exibirMenuPrincipal();
            int opcao = lerOpcao();
            switch (opcao) {
                case 1: fazerLogin(); break;
                case 2: cadastrarParticipante(); break;
                case 3: consultarEventos(); break;
                case 4: realizarInscricao(); break;
                case 5: cancelarInscricao(); break;
                case 6: consultarIngressos(); break;
                case 7: validarIngresso(); break;
                case 0:
                    running = false;
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                default: System.out.println("Opção inválida!");
            }
            if (sistema.isAutenticado()) {
                menuAdminLoop();
            }
        }
        scanner.close();
    }

    private static void exibirMenuPrincipal() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Login");
        System.out.println("2. Cadastrar Participante");
        System.out.println("3. Consultar Eventos");
        System.out.println("4. Realizar Inscrição");
        System.out.println("5. Cancelar Inscrição");
        System.out.println("6. Consultar Ingressos");
        System.out.println("7. Validar Ingresso");
        System.out.println("0. Sair");
    }

    private static void exibirMenuAdmin() {
        System.out.println("\n--- MENU ADMINISTRATIVO ---");
        System.out.println("1. Criar Evento");
        System.out.println("2. Editar Evento");
        System.out.println("3. Excluir Evento");
        System.out.println("4. Consultar Usuários");
        System.out.println("5. Cadastrar Organizador");
        System.out.println("6. Relatório de Participantes");
        System.out.println("7. Relatório Financeiro");
        System.out.println("8. Relatório de Eventos");
        System.out.println("9. Gerenciar Inscritos");
        System.out.println("0. Logout");
    }

    private static int lerOpcao() {
        try {
            System.out.print("Escolha uma opção: ");
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void fazerLogin() {
        String login = prompt("Login: ");
        String senha = prompt("Senha: ");
        try {
            Usuario u = sistema.login(login, senha);
            System.out.println("Bem-vindo(a), " + u.getNome() + "! [" +
                    (u instanceof Administrador ? "Administrador" : "Organizador") + "]");
        } catch (AutenticacaoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void menuAdminLoop() {
        while (sistema.isAutenticado()) {
            exibirMenuAdmin();
            int opcao = lerOpcao();
            switch (opcao) {
                case 1: criarEvento(); break;
                case 2: editarEvento(); break;
                case 3: excluirEvento(); break;
                case 4: consultarUsuarios(); break;
                case 5: cadastrarOrganizador(); break;
                case 6: sistema.gerarRelatorioParticipantes(); break;
                case 7: sistema.gerarRelatorioFinanceiro(); break;
                case 8: sistema.gerarRelatorioEventos(); break;
                case 9: gerenciarInscritos(); break;
                case 0:
                    sistema.logout();
                    System.out.println("Logout realizado com sucesso!");
                    break;
                default: System.out.println("Opção inválida!");
            }
        }
    }

    private static void cadastrarParticipante() {
        System.out.println("\n--- Cadastro de Participante ---");
        try {
            String nome = prompt("Nome: ");
            String cpf = prompt("CPF (xxx.xxx.xxx-xx): ");
            String email = prompt("Email: ");
            int idade = Integer.parseInt(prompt("Idade: "));
            String dataNasc = prompt("Data de nascimento (dd/MM/yyyy): ");

            if (nome.isEmpty() || cpf.isEmpty() || email.isEmpty()) {
                System.out.println("Erro: Campos obrigatórios não preenchidos.");
                return;
            }
            sistema.cadastrarParticipante(new Participante(nome, idade, cpf, dataNasc, email));
        } catch (NumberFormatException e) {
            System.out.println("Erro: Idade inválida.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void consultarEventos() {
        ListaGenerica<Evento> eventos = sistema.getEventos();
        System.out.println("\n========================================");
        System.out.println("         LISTA DE EVENTOS");
        System.out.println("========================================");
        if (eventos.estaVazia()) {
            System.out.println("Nenhum evento cadastrado.");
        } else {
            for (int i = 0; i < eventos.tamanho(); i++) {
                Evento e = eventos.obter(i);
                System.out.println(e);
                System.out.println("  Vagas disponíveis: " + e.getVagasDisponiveis()
                        + " | Lotado: " + (e.isLotado() ? "Sim" : "Não"));
                System.out.println();
            }
        }
        System.out.println("========================================");
    }

    private static void realizarInscricao() {
        System.out.println("\n--- Realizar Inscrição ---");
        consultarEventos();
        try {
            String cpf = prompt("CPF do participante: ");
            int idEvento = Integer.parseInt(prompt("ID do evento: "));
            sistema.realizarInscricao(cpf, idEvento);
        } catch (NumberFormatException e) {
            System.out.println("Erro: ID inválido.");
        } catch (EventoLotadoException | InscricaoDuplicadaException | IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void cancelarInscricao() {
        System.out.println("\n--- Cancelar Inscrição ---");
        try {
            String cpf = prompt("CPF do participante: ");
            int idEvento = Integer.parseInt(prompt("ID do evento: "));
            sistema.cancelarInscricao(cpf, idEvento);
        } catch (NumberFormatException e) {
            System.out.println("Erro: ID inválido.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void consultarIngressos() {
        System.out.println("\n--- Consultar Ingressos ---");
        String codigo = prompt("Código do ingresso (ou ENTER para listar todos): ");

        if (codigo.isEmpty()) {
            ListaGenerica<Ingresso> todos = sistema.getIngressos();
            if (todos.estaVazia()) {
                System.out.println("Nenhum ingresso emitido.");
            } else {
                for (int i = 0; i < todos.tamanho(); i++) {
                    System.out.println(todos.obter(i));
                }
            }
        } else {
            Ingresso ing = sistema.buscarIngresso(codigo);
            System.out.println(ing == null ? "Ingresso não encontrado." : ing);
        }
    }

    private static void validarIngresso() {
        System.out.println("\n--- Validar Ingresso ---");
        sistema.validarIngresso(prompt("Código do ingresso: "));
    }

    private static void criarEvento() {
        System.out.println("\n--- Criar Evento ---");
        try {
            System.out.println("Tipo de evento: 1-Workshop  2-Palestra  3-Feira");
            int tipo = Integer.parseInt(prompt("Tipo: "));
            String titulo = prompt("Título: ");
            String descricao = prompt("Descrição: ");
            LocalDateTime dataHora = LocalDateTime.parse(prompt("Data e hora (dd/MM/yyyy HH:mm): "), FMT);
            int capacidade = Integer.parseInt(prompt("Capacidade máxima: "));
            String nomeLocal = prompt("Nome do local: ");
            String endereco = prompt("Endereço do local: ");

            LocalEvento local = new LocalEvento(sistema.gerarProximoIdLocal(), nomeLocal, endereco, capacidade);
            int id = sistema.gerarProximoIdEvento();
            Evento evento;

            switch (tipo) {
                case 1:
                    evento = new Workshop(id, titulo, descricao, dataHora, capacidade, local, prompt("Tema do Workshop: "));
                    break;
                case 2:
                    evento = new Palestra(id, titulo, descricao, dataHora, capacidade, local, prompt("Nome do Palestrante: "));
                    break;
                case 3:
                    evento = new Feira(id, titulo, descricao, dataHora, capacidade, local, prompt("Atratividades da Feira: "));
                    break;
                default:
                    System.out.println("Tipo inválido.");
                    return;
            }
            sistema.criarEvento(evento);
        } catch (DateTimeParseException e) {
            System.out.println("Erro: Formato de data inválido. Use dd/MM/yyyy HH:mm");
        } catch (NumberFormatException e) {
            System.out.println("Erro: Valor numérico inválido.");
        } catch (AutenticacaoException | IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void editarEvento() {
        System.out.println("\n--- Editar Evento ---");
        consultarEventos();
        try {
            int id = Integer.parseInt(prompt("ID do evento a editar: "));
            String titulo = prompt("Novo título: ");
            String descricao = prompt("Nova descrição: ");
            sistema.editarEvento(id, titulo, descricao);
        } catch (NumberFormatException e) {
            System.out.println("Erro: ID inválido.");
        } catch (AutenticacaoException | IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void excluirEvento() {
        System.out.println("\n--- Excluir Evento ---");
        consultarEventos();
        try {
            int id = Integer.parseInt(prompt("ID do evento a excluir: "));
            if (prompt("Confirma exclusão? (s/n): ").equalsIgnoreCase("s")) {
                sistema.excluirEvento(id);
            } else {
                System.out.println("Exclusão cancelada.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: ID inválido.");
        } catch (AutenticacaoException | IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void consultarUsuarios() {
        ListaGenerica<Usuario> usuarios = sistema.getUsuarios();
        System.out.println("\n--- Usuários Cadastrados ---");
        if (usuarios.estaVazia()) {
            System.out.println("Nenhum usuário.");
        } else {
            for (int i = 0; i < usuarios.tamanho(); i++) {
                System.out.println("  " + usuarios.obter(i));
            }
        }
    }

    private static void cadastrarOrganizador() {
        System.out.println("\n--- Cadastrar Organizador ---");
        try {
            String nome = prompt("Nome: ");
            String cpf = prompt("CPF: ");
            int idade = Integer.parseInt(prompt("Idade: "));
            String dataNasc = prompt("Data de nascimento (dd/MM/yyyy): ");
            String login = prompt("Login: ");
            String senha = prompt("Senha: ");
            sistema.cadastrarUsuario(new Organizador(nome, idade, cpf, dataNasc, login, senha));
        } catch (NumberFormatException e) {
            System.out.println("Erro: Idade inválida.");
        } catch (AutenticacaoException | IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void gerenciarInscritos() {
        System.out.println("\n--- Gerenciar Inscritos ---");
        consultarEventos();
        try {
            int id = Integer.parseInt(prompt("ID do evento: "));
            Evento e = sistema.buscarEventoPorId(id);
            if (e == null) {
                System.out.println("Evento não encontrado.");
                return;
            }

            ListaGenerica<Participante> inscritos = e.getParticipantes();
            System.out.println("\nInscritos em '" + e.getTitulo() + "' (" + inscritos.tamanho() + "/" + e.getCapacidadeMaxima() + "):");
            if (inscritos.estaVazia()) {
                System.out.println("  Nenhum inscrito.");
            } else {
                for (int i = 0; i < inscritos.tamanho(); i++) {
                    System.out.println("  " + (i + 1) + ". " + inscritos.obter(i));
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: ID inválido.");
        }
    }

    private static String prompt(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }
}