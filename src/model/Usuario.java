package model;

public abstract class Usuario extends Pessoa {
    private String login;
    private String senha;

    public Usuario(String nome, int idade, String cpf, String dataNascimento, String login, String senha) {
        super(nome, idade, cpf, dataNascimento);
        this.login = login;
        this.senha = senha;
    }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    @Override
    public String toString() {
        return super.toString() + " | Login: " + login;
    }
}