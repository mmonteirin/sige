package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ingresso {
    private String codigo;
    private String status; // EMITIDO, UTILIZADO, CANCELADO
    private LocalDateTime dataEmissao;

    public Ingresso(String codigo) {
        this.codigo = codigo;
        this.status = "EMITIDO";
        this.dataEmissao = LocalDateTime.now();
    }

    public String getCodigo() { return codigo; }
    public String getStatus() { return status; }
    public LocalDateTime getDataEmissao() { return dataEmissao; }

    public boolean isValido() {
        return status.equals("EMITIDO");
    }

    public void utilizar() {
        if (!status.equals("EMITIDO")) {
            throw new IllegalStateException("Ingresso não pode ser utilizado. Status atual: " + status);
        }
        this.status = "UTILIZADO";
    }

    public void cancelar() {
        this.status = "CANCELADO";
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return "Ingresso [" + codigo + "] | Status: " + status + " | Emitido em: " + dataEmissao.format(fmt);
    }
}