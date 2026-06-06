package service;

import estrutura.ListaGenerica;
import exception.AutenticacaoException;
import exception.EventoLotadoException;
import exception.InscricaoDuplicadaException;
import model.*;

import java.time.LocalDateTime;

public class SistemaEventos {

    private ListaGenerica<Evento>      eventos;
    private ListaGenerica<Usuario>     usuarios;
    private ListaGenerica<Participante> participantes;
    private ListaGenerica<Ingresso>    ingressos;
    private ListaGenerica<Pagamento>   pagamentos;
    private Usuario usuarioLogado;
    private int contadorPagamento = 1;
    private int proximoIdEvento   = 4;
    private int proximoIdLocal    = 4;

    public SistemaEventos() {
        eventos       = new ListaGenerica<>();
        usuarios      = new ListaGenerica<>();
        participantes = new ListaGenerica<>();
        ingressos     = new ListaGenerica<>();
        pagamentos    = new ListaGenerica<>();
        usuarioLogado = null;
        popularDadosIniciais();
    }

    // ------------------------------------------------------------------ //
    //  Dados de demonstração
    // ------------------------------------------------------------------ //

    private void popularDadosIniciais() {
        Administrador admin = new Administrador("Admin Sistema", 30, "000.000.000-00",
                "01/01/1994", "admin", "admin123");
        Organizador org = new Organizador("João Organizador", 35, "111.111.111-11",
                "10/05/1989", "joao", "joao123");
        usuarios.adicionar(admin);
        usuarios.adicionar(org);

        LocalEvento local1 = new LocalEvento(1, "Auditório Central",    "Rua das Flores, 100",  50);
        LocalEvento local2 = new LocalEvento(2, "Sala Tecnologia",      "Av. Principal, 200",   30);
        LocalEvento local3 = new LocalEvento(3, "Pavilhão Expo",        "Rua Expo, 300",       200);

        LocalDateTime futuro1 = LocalDateTime.now().plusDays(10);
        LocalDateTime futuro2 = LocalDateTime.now().plusDays(20);
        LocalDateTime futuro3 = LocalDateTime.now().plusDays(5);

        eventos.adicionar(new Workshop(1, "Workshop Java Avançado",
                "Técnicas avançadas de Java", futuro1, 5, local2, "Java OOP & Collections"));
        eventos.adicionar(new Palestra(2, "Palestra Inteligência Artificial",
                "Tendências em IA", futuro2, 50, local1, "Prof. Dr. Silva"));
        eventos.adicionar(new Feira(3, "Feira de Tecnologia 2026",
                "Mostra de inovações", futuro3, 200, local3, "Robótica, IA, Cloud"));
    }

    // ------------------------------------------------------------------ //
    //  Autenticação
    // ------------------------------------------------------------------ //

    public Usuario login(String login, String senha) throws AutenticacaoException {
        for (int i = 0; i < usuarios.tamanho(); i++) {
            Usuario u = usuarios.obter(i);
            if (u instanceof Autenticavel) {
                if (((Autenticavel) u).autenticar(login, senha)) {
                    this.usuarioLogado = u;
                    return u;
                }
            }
        }
        throw new AutenticacaoException("Login ou senha inválidos!");
    }

    public void logout() { this.usuarioLogado = null; }

    public Usuario getUsuarioLogado() { return usuarioLogado; }

    public boolean isAutenticado() { return usuarioLogado != null; }

    private void verificarAutenticacao() throws AutenticacaoException {
        if (!isAutenticado()) {
            throw new AutenticacaoException("Acesso negado! Faça login primeiro.");
        }
    }

    // ------------------------------------------------------------------ //
    //  Participantes
    // ------------------------------------------------------------------ //

    public void cadastrarParticipante(Participante p) {
        for (int i = 0; i < participantes.tamanho(); i++) {
            if (participantes.obter(i).getCpf().equals(p.getCpf())) {
                throw new IllegalArgumentException("CPF já cadastrado: " + p.getCpf());
            }
        }
        participantes.adicionar(p);
        System.out.println("Participante '" + p.getNome() + "' cadastrado com sucesso!");
    }

    public ListaGenerica<Participante> getParticipantes() { return participantes; }

    public Participante buscarParticipantePorCpf(String cpf) {
        for (int i = 0; i < participantes.tamanho(); i++) {
            Participante p = participantes.obter(i);
            if (p.getCpf().equals(cpf)) return p;
        }
        return null;
    }

    // ------------------------------------------------------------------ //
    //  Usuários
    // ------------------------------------------------------------------ //

    public void cadastrarUsuario(Usuario u) throws AutenticacaoException {
        verificarAutenticacao();
        for (int i = 0; i < usuarios.tamanho(); i++) {
            if (usuarios.obter(i).getLogin().equals(u.getLogin())) {
                throw new IllegalArgumentException("Login já existente: " + u.getLogin());
            }
        }
        usuarios.adicionar(u);
        System.out.println("Usuário '" + u.getNome() + "' cadastrado com sucesso!");
    }

    public ListaGenerica<Usuario> getUsuarios() { return usuarios; }

    // ------------------------------------------------------------------ //
    //  Eventos
    // ------------------------------------------------------------------ //

    public void criarEvento(Evento evento) throws AutenticacaoException {
        verificarAutenticacao();
        if (evento.getDataHora().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Não é possível cadastrar evento com data passada!");
        }
        eventos.adicionar(evento);
        System.out.println("Evento '" + evento.getTitulo() + "' criado com sucesso!");
    }

    public void editarEvento(int id, String novoTitulo, String novaDescricao)
            throws AutenticacaoException {
        verificarAutenticacao();
        Evento e = buscarEventoPorId(id);
        if (e == null) throw new IllegalArgumentException("Evento não encontrado: ID " + id);
        e.setTitulo(novoTitulo);
        e.setDescricao(novaDescricao);
        System.out.println("Evento atualizado com sucesso!");
    }

    public void excluirEvento(int id) throws AutenticacaoException {
        verificarAutenticacao();
        Evento e = buscarEventoPorId(id);
        if (e == null) throw new IllegalArgumentException("Evento não encontrado: ID " + id);
        eventos.remover(e);
        System.out.println("Evento '" + e.getTitulo() + "' removido com sucesso!");
    }

    public ListaGenerica<Evento> getEventos() { return eventos; }

    public Evento buscarEventoPorId(int id) {
        for (int i = 0; i < eventos.tamanho(); i++) {
            Evento e = eventos.obter(i);
            if (e.getId() == id) return e;
        }
        return null;
    }

    public int gerarProximoIdEvento() { return proximoIdEvento++; }
    public int gerarProximoIdLocal()  { return proximoIdLocal++; }

    // ------------------------------------------------------------------ //
    //  Inscrições
    // ------------------------------------------------------------------ //

    public Ingresso realizarInscricao(String cpfParticipante, int idEvento)
            throws EventoLotadoException, InscricaoDuplicadaException {
        Participante p = buscarParticipantePorCpf(cpfParticipante);
        if (p == null)
            throw new IllegalArgumentException("Participante não encontrado com CPF: " + cpfParticipante);

        Evento e = buscarEventoPorId(idEvento);
        if (e == null)
            throw new IllegalArgumentException("Evento não encontrado: ID " + idEvento);

        Ingresso ingresso = e.adicionarParticipante(p);
        ingressos.adicionar(ingresso);

        Pagamento pgto = new Pagamento(contadorPagamento++, 0.0);
        pgto.processar();
        pagamentos.adicionar(pgto);

        System.out.println("Inscrição realizada com sucesso!");
        System.out.println("Ingresso emitido: " + ingresso.getCodigo());
        return ingresso;
    }

    public void cancelarInscricao(String cpfParticipante, int idEvento) {
        Participante p = buscarParticipantePorCpf(cpfParticipante);
        if (p == null) throw new IllegalArgumentException("Participante não encontrado!");

        Evento e = buscarEventoPorId(idEvento);
        if (e == null) throw new IllegalArgumentException("Evento não encontrado!");

        boolean inscrito = false;
        for (int i = 0; i < e.getParticipantes().tamanho(); i++) {
            if (e.getParticipantes().obter(i).getCpf().equals(cpfParticipante)) {
                inscrito = true;
                break;
            }
        }
        if (!inscrito) throw new IllegalArgumentException("Participante não está inscrito neste evento!");

        e.removerParticipante(p);
        System.out.println("Inscrição cancelada com sucesso!");
    }

    // ------------------------------------------------------------------ //
    //  Ingressos
    // ------------------------------------------------------------------ //

    public ListaGenerica<Ingresso> getIngressos() { return ingressos; }

    public Ingresso buscarIngresso(String codigo) {
        for (int i = 0; i < ingressos.tamanho(); i++) {
            Ingresso ing = ingressos.obter(i);
            if (ing.getCodigo().equals(codigo)) return ing;
        }
        return null;
    }

    public void validarIngresso(String codigo) {
        Ingresso ing = buscarIngresso(codigo);
        if (ing == null) {
            System.out.println("Ingresso não encontrado: " + codigo);
            return;
        }
        if (ing.isValido()) {
            ing.utilizar();
            System.out.println("Ingresso validado e utilizado com sucesso!");
        } else {
            System.out.println("Ingresso inválido! Status: " + ing.getStatus());
        }
    }

    // ------------------------------------------------------------------ //
    //  Relatórios
    // ------------------------------------------------------------------ //

    public void gerarRelatorioParticipantes() { Relatorio.relatorioParticipantes(participantes); }
    public void gerarRelatorioFinanceiro()    { Relatorio.relatorioFinanceiro(eventos); }
    public void gerarRelatorioEventos()       { Relatorio.relatorioEventos(eventos); }
}
