package model;

public class LocalEvento {
    private int id;
    private String nomeLocal;
    private String endereco;
    private int capacidade;

    public LocalEvento(int id, String nomeLocal, String endereco, int capacidade) {
        this.id = id;
        this.nomeLocal = nomeLocal;
        this.endereco = endereco;
        this.capacidade = capacidade;
    }

    public int getId() { return id; }
    public String getNomeLocal() { return nomeLocal; }
    public void setNomeLocal(String nomeLocal) { this.nomeLocal = nomeLocal; }
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public int getCapacidade() { return capacidade; }
    public void setCapacidade(int capacidade) { this.capacidade = capacidade; }

    @Override
    public String toString() {
        return nomeLocal + " | Endereço: " + endereco + " | Cap.: " + capacidade;
    }
}