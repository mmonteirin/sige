package model;

public class Organizador extends Usuario implements Autenticavel {

    public Organizador(String nome, int idade, String cpf, String dataNascimento,
                       String login, String senha) {
        super(nome, idade, cpf, dataNascimento, login, senha);
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return getLogin().equals(login) && getSenha().equals(senha);
    }

    public void criarEvento(Evento evento, java.util.List<Evento> listaEventos) {
        listaEventos.add(evento);
        System.out.println("Evento '" + evento.getTitulo() + "' criado com sucesso.");
    }

    public void editarEvento(Evento evento) {
        System.out.println("Evento '" + evento.getTitulo() + "' disponível para edição.");
    }

    public void validarEvento(Evento evento) {
        System.out.println("Evento '" + evento.getTitulo() + "' validado.");
    }

    public void removerEvento(Evento evento, java.util.List<Evento> listaEventos) {
        listaEventos.remove(evento);
        System.out.println("Evento '" + evento.getTitulo() + "' removido.");
    }

    @Override
    public String toString() {
        return "[Organizador] " + super.toString();
    }
}