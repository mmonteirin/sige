package model;

import java.time.LocalDateTime;

public class Workshop extends Evento {
    private String tema;

    public Workshop(int id, String titulo, String descricao, LocalDateTime dataHora,
                    int capacidadeMaxima, LocalEvento localEvento, String tema) {
        super(id, titulo, descricao, dataHora, capacidadeMaxima, localEvento);
        this.tema = tema;
    }

    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }

    @Override
    public String getTipo() { return "Workshop"; }

    @Override
    public String toString() {
        return super.toString() + " | Tema: " + tema;
    }
}