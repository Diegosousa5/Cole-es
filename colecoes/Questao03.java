package colecoes;

import java.util.*;

public class Questao03 {

    // COMPARATIVO DAS IMPLEMENTAÇÕES DE SET:

    // HashSet:
    // - Ordem: Nenhuma.
    // - Complexidade: O(1) para tudo. É o mais rápido.
    // - Memória: Otimizada (mais leve).

    // LinkedHashSet:
    // - Ordem: Mantém a ordem de inserção.
    // - Complexidade: O(1) para tudo.
    // - Memória: Maior que o HashSet (precisa de memória extra para a lista).

    // TreeSet:
    // - Ordem: Ordenação natural (alfabética/numérica).
    // - Complexidade: O(log n). É o mais lento entre os três.
    // - Memória: Maior (precisa de memória para os nós da árvore).

    public static void main(String[] args) {
        // Exemplo visual:
        Set<String> hash = new HashSet<>(Arrays.asList("C", "A", "B"));
        Set<String> linked = new LinkedHashSet<>(Arrays.asList("C", "A", "B"));
        Set<String> tree = new TreeSet<>(Arrays.asList("C", "A", "B"));

        System.out.println("HashSet (aleatório): " + hash);
        System.out.println("LinkedHashSet (ordem de inserção): " + linked);
        System.out.println("TreeSet (ordenado): " + tree);
    }
}