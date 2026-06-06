package model;

import estrutura.ListaGenerica;
import exception.EventoLotadoException;
import exception.InscricaoDuplicadaException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Evento implements Gerenciavel<Evento> {
    private int id;
    private String titulo;
    private String descricao;
    private LocalDateTime dataHora;
    private int capacidadeMaxima;
    private LocalEvento localEvento;
    private ListaGenerica<Participante> participantes;

    public Evento(int id, String titulo, String descricao, LocalDateTime dataHora,
                  int capacidadeMaxima, LocalEvento localEvento) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataHora = dataHora;
        this.capacidadeMaxima = capacidadeMaxima;
        this.localEvento = localEvento;
        this.participantes = new ListaGenerica<>();
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public int getCapacidadeMaxima() { return capacidadeMaxima; }
    public void setCapacidadeMaxima(int cap) { this.capacidadeMaxima = cap; }

    public LocalEvento getLocalEvento() { return localEvento; }
    public void setLocalEvento(LocalEvento localEvento) { this.localEvento = localEvento; }

    public ListaGenerica<Participante> getParticipantes() { return participantes; }

    // ------------------------------------------------------------------ //
    //  Gerenciamento de participantes
    // ------------------------------------------------------------------ //

    public Ingresso adicionarParticipante(Participante p)
            throws EventoLotadoException, InscricaoDuplicadaException {

        if (isLotado()) {
            throw new EventoLotadoException("Evento '" + titulo + "' está lotado!");
        }
        // Verifica inscrição duplicada
        for (int i = 0; i < participantes.tamanho(); i++) {
            if (participantes.obter(i).getCpf().equals(p.getCpf())) {
                throw new InscricaoDuplicadaException("Participante já inscrito neste evento!");
            }
        }

        participantes.adicionar(p);
        p.inscreverEvento(this);

        String codigo = "ING-" + id + "-" + participantes.tamanho();
        return new Ingresso(codigo);
    }

    public void removerParticipante(Participante p) {
        participantes.remover(p);
        p.cancelarInscricaoEvento(this);
    }

    // ------------------------------------------------------------------ //
    //  Consultas
    // ------------------------------------------------------------------ //

    public int getVagasDisponiveis() {
        return capacidadeMaxima - participantes.tamanho();
    }

    public boolean isLotado() {
        return participantes.tamanho() >= capacidadeMaxima;
    }

    // Método abstrato
    public abstract String getTipo();

    // ------------------------------------------------------------------ //
    //  Implementação da interface Gerenciavel (delegada ao SistemaEventos)
    // ------------------------------------------------------------------ //

    @Override
    public void adicionar(Evento item) { /* gerenciado pelo SistemaEventos */ }

    @Override
    public void editar(Evento item) { /* gerenciado pelo SistemaEventos */ }

    @Override
    public void remover(Evento item) { /* gerenciado pelo SistemaEventos */ }

    @Override
    public ListaGenerica<Evento> listar() { return new ListaGenerica<>(); }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return "ID: " + id + " | " + getTipo() + " - " + titulo
                + " | Data: " + dataHora.format(fmt)
                + " | Local: " + localEvento.getNomeLocal()
                + " | Capacidade: " + capacidadeMaxima
                + " | Inscritos: " + participantes.tamanho();
    }
}
