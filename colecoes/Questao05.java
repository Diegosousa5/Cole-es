package colecoes;

import java.util.Stack;

public class Questao05 {
    // A pilha armazena os títulos das páginas visitadas
    private Stack<String> historico = new Stack<>();

    public void visitarPagina(String titulo) {
        historico.push(titulo);
        System.out.println("Visitando: " + titulo);
    }

    public void voltarPagina() {
        if (!historico.isEmpty()) {
            String removido = historico.pop();
            System.out.println("Você saiu de: " + removido);

            if (!historico.isEmpty()) {
                System.out.println("Página atual: " + historico.peek());
            } else {
                System.out.println("Histórico vazio.");
            }
        } else {
            System.out.println("Nenhuma página para voltar.");
        }
    }

    public static void main(String[] args) {
        Questao05 navegador = new Questao05();

        navegador.visitarPagina("Google.com");
        navegador.visitarPagina("GitHub.com");
        navegador.visitarPagina("StackOverflow.com");

        System.out.println("--- Voltar ---");
        navegador.voltarPagina();
        navegador.voltarPagina();
    }
}