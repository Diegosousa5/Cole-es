package colecoes;

import java.util.HashMap;
import java.util.Map;

public class Questao04 {
    // Usamos Map porque ele garante que a chave (email) seja única.
    // Se tentarmos inserir um email que já existe, o Map sobrescreve ou ignora,
    // cumprindo a regra de não haver usuários duplicados.

    private Map<String, Usuario> usuarios = new HashMap<>();

    public void adicionarUsuario(String email, String nome, String senha) {
        if (usuarios.containsKey(email)) {
            System.out.println("Erro: Usuário com e-mail " + email + " já existe.");
        } else {
            usuarios.put(email, new Usuario(nome, senha));
            System.out.println("Usuário " + nome + " adicionado.");
        }
    }

    public void removerUsuario(String email) {
        usuarios.remove(email);
        System.out.println("Usuário do e-mail " + email + " removido.");
    }

    public void listarUsuarios() {
        System.out.println("Lista de usuários: " + usuarios);
    }

    // Classe auxiliar para guardar os dados
    static class Usuario {
        String nome, senha;
        Usuario(String nome, String senha) { this.nome = nome; this.senha = senha; }
        public String toString() { return "[Nome: " + nome + "]"; }
    }

    public static void main(String[] args) {
        Questao04 sistema = new Questao04();
        sistema.adicionarUsuario("teste@email.com", "Joao", "123");
        sistema.adicionarUsuario("teste@email.com", "Maria", "456"); // Vai dar erro
        sistema.listarUsuarios();
        sistema.removerUsuario("teste@email.com");
    }
}