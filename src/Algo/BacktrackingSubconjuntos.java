package Algo;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class BacktrackingSubconjuntos {


    private static void encontrarSubconjuntos(int[] conjunto, int N, int inicio,
                                              List<Integer> subconjuntoAtual,
                                              List<List<Integer>> resultados) {

        if (subconjuntoAtual.size() == N) {
            resultados.add(new ArrayList<>(subconjuntoAtual));
            System.out.println("  Solução encontrada: " + subconjuntoAtual);
            return;
        }

        for (int i = inicio; i < conjunto.length; i++) {

            subconjuntoAtual.add(conjunto[i]);

            encontrarSubconjuntos(conjunto, N, i + 1, subconjuntoAtual, resultados);

            subconjuntoAtual.remove(subconjuntoAtual.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] conjuntoS = {1, 2, 3, 4};
        int N_elementos = 2;

        List<List<Integer>> todosSubconjuntos = new ArrayList<>();

        System.out.println("--- Algoritmo Backtracking em Ação (Subconjuntos de N Elementos) ---");
        System.out.println("Conjunto S: " + Arrays.toString(conjuntoS) + ", N: " + N_elementos);

        encontrarSubconjuntos(conjuntoS, N_elementos, 0, new ArrayList<>(), todosSubconjuntos);

        System.out.println("\n--- Resultado Final (Backtracking Subconjuntos) ---");
        System.out.println("Todos os Subconjuntos de tamanho " + N_elementos + ": " + todosSubconjuntos);
    }
}
