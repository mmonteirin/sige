package model;

import java.time.LocalDateTime;

public class Feira extends Evento {
    private String atratividades;

    public Feira(int id, String titulo, String descricao, LocalDateTime dataHora,
                 int capacidadeMaxima, LocalEvento localEvento, String atratividades) {
        super(id, titulo, descricao, dataHora, capacidadeMaxima, localEvento);
        this.atratividades = atratividades;
    }

    public String getAtratividades() { return atratividades; }
    public void setAtratividades(String atratividades) { this.atratividades = atratividades; }

    @Override
    public String getTipo() { return "Feira"; }

    @Override
    public String toString() {
        return super.toString() + " | Atratividades: " + atratividades;
    }
}