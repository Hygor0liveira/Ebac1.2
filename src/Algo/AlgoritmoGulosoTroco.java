package Algo;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class AlgoritmoGulosoTroco {


    public static List<Integer> calcularTrocoGuloso(int valorTotal, int[] moedas) {
        List<Integer> moedasDisponiveis = new ArrayList<>();
        for (int moeda : moedas) {
            moedasDisponiveis.add(moeda);
        }

        Collections.sort(moedasDisponiveis, Collections.reverseOrder());

        List<Integer> troco = new ArrayList<>();
        int restante = valorTotal;

        System.out.println("\n--- Algoritmo Guloso em Ação (Troco) ---");
        System.out.println("Valor total a dar de troco: " + valorTotal);
        System.out.println("Moedas disponíveis: " + moedasDisponiveis);

        for (int moeda : moedasDisponiveis) {
            // 3. Enquanto a moeda for menor ou igual ao valor restante, use-a.
            while (restante >= moeda) {
                restante -= moeda;
                troco.add(moeda);
                System.out.println("Usou moeda de " + moeda + ". Restante: " + restante + ". Troco atual: " + troco);
            }
        }

        if (restante == 0) {
            return troco;
        } else {

            System.out.println("AVISO: Não foi possível dar o troco exato com as moedas fornecidas.");
            return new ArrayList<>();
        }
    }

    public static void main(String[] args) {
        int quantia = 18;
        int[] moedas = {5, 2, 1};

        List<Integer> resultadoTroco = calcularTrocoGuloso(quantia, moedas);

        System.out.println("\n--- Resultado Final (Troco Guloso) ---");
        System.out.println("Troco para " + quantia + ": " + resultadoTroco);
        System.out.println("Número total de moedas: " + resultadoTroco.size());
    }
}