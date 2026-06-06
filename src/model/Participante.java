package model;

import estrutura.ListaGenerica;

public class Participante extends Pessoa {
    private String email;
    private ListaGenerica<Evento> eventosInscritos;

    public Participante(String nome, int idade, String cpf, String dataNascimento, String email) {
        super(nome, idade, cpf, dataNascimento);
        this.email = email;
        this.eventosInscritos = new ListaGenerica<>();
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public ListaGenerica<Evento> getEventosInscritos() { return eventosInscritos; }

    public void inscreverEvento(Evento evento) {
        eventosInscritos.adicionar(evento);
    }

    public void cancelarInscricaoEvento(Evento evento) {
        eventosInscritos.remover(evento);
    }

    @Override
    public String toString() {
        return super.toString() + " | Email: " + email;
    }
}
