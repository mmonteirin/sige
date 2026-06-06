package model;

import java.time.LocalDateTime;

public class Palestra extends Evento {
    private String palestrante;

    public Palestra(int id, String titulo, String descricao, LocalDateTime dataHora,
                    int capacidadeMaxima, LocalEvento localEvento, String palestrante) {
        super(id, titulo, descricao, dataHora, capacidadeMaxima, localEvento);
        this.palestrante = palestrante;
    }

    public String getPalestrante() { return palestrante; }
    public void setPalestrante(String palestrante) { this.palestrante = palestrante; }

    @Override
    public String getTipo() { return "Palestra"; }

    @Override
    public String toString() {
        return super.toString() + " | Palestrante: " + palestrante;
    }
}