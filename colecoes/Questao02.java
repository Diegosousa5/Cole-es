package colecoes;

import java.util.*;

public class Questao02 {

    // PRINCIPAIS DIFERENÇAS:

    // List:
    // - Armazena elementos mantendo uma ordem específica.
    // - Permite valores duplicados.
    // - Exemplo: Lista de compras ou histórico de mensagens.

    // Set:
    // - Não permite elementos duplicados.
    // - Geralmente não garante a ordem dos itens.
    // - Exemplo: Cadastro de e-mails únicos ou lista de números de rifa.

    // Map:
    // - Armazena dados em pares de chave e valor.
    // - Cada chave é única e aponta para um valor.
    // - Exemplo: Dicionário ou agenda onde o nome é a chave e o telefone é o valor.

    public static void main(String[] args) {

        List<String> lista = new ArrayList<>();
        lista.add("Java");
        lista.add("Java");

        Set<String> conjunto = new HashSet<>();
        conjunto.add("Java");
        conjunto.add("Java");

        Map<Integer, String> mapa = new HashMap<>();
        mapa.put(1, "Usuario A");
        mapa.put(2, "Usuario B");

        System.out.println("List: " + lista);
        System.out.println("Set: " + conjunto);
        System.out.println("Map: " + mapa);
    }
}