package colecoes;

import java.util.*;
import java.util.stream.Collectors;

public class Questao06 {
    public static void main(String[] args) {

        // 1. Remover elementos menores que 0
        List<Integer> numeros = Arrays.asList(10, -5, 3, -1, 0, 8);
        List<Integer> positivos = numeros.stream()
                .filter(n -> n >= 0)
                .collect(Collectors.toList());
        System.out.println("Positivos: " + positivos);

        // 2. Exibir strings que iniciam com "P"
        List<String> palavras = Arrays.asList("Java", "Python", "PHP", "C#");
        palavras.stream()
                .filter(s -> s.startsWith("P"))
                .forEach(System.out::println);

        // 3. Palavras únicas de um parágrafo
        String texto = "java e java e programacao";
        Set<String> unicas = Arrays.stream(texto.split(" "))
                .collect(Collectors.toSet());
        System.out.println("Palavras únicas: " + unicas);
    }
}