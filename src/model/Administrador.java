package model;

import estrutura.ListaGenerica;

public class Administrador extends Usuario implements Autenticavel {

    public Administrador(String nome, int idade, String cpf, String dataNascimento,
                         String login, String senha) {
        super(nome, idade, cpf, dataNascimento, login, senha);
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return getLogin().equals(login) && getSenha().equals(senha);
    }

    public void gerarRelatorios() {
        System.out.println("Gerando relatórios administrativos...");
    }

    public void gerenciarUsuarios(ListaGenerica<Usuario> usuarios) {
        System.out.println("Total de usuários cadastrados: " + usuarios.tamanho());
        for (int i = 0; i < usuarios.tamanho(); i++) {
            System.out.println("  " + usuarios.obter(i));
        }
    }

    @Override
    public String toString() {
        return "[Administrador] " + super.toString();
    }
}
