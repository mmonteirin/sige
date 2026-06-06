package model;

public abstract class Pessoa {
    private String nome;
    private int idade;
    private String cpf;
    private String dataNascimento;

    public Pessoa(String nome, int idade, String cpf, String dataNascimento) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }

    @Override
    public String toString() {
        return "Nome: " + nome + " | CPF: " + cpf + " | Idade: " + idade;
    }
}