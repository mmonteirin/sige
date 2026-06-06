package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pagamento {
    private int id;
    private double valor;
    private String status; // PENDENTE, PROCESSADO, CANCELADO
    private LocalDateTime dataPagamento;

    public Pagamento(int id, double valor) {
        this.id = id;
        this.valor = valor;
        this.status = "PENDENTE";
        this.dataPagamento = LocalDateTime.now();
    }

    public int getId() { return id; }
    public double getValor() { return valor; }
    public String getStatus() { return status; }
    public LocalDateTime getDataPagamento() { return dataPagamento; }

    public void processar() {
        this.status = "PROCESSADO";
        this.dataPagamento = LocalDateTime.now();
    }

    public void cancelar() {
        this.status = "CANCELADO";
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format("Pagamento #%d | Valor: R$ %.2f | Status: %s | Data: %s",
                id, valor, status, dataPagamento.format(fmt));
    }
}