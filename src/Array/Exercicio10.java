package Array;

import java.util.Arrays;   // biblioteca com sort()
import java.util.Random;   // biblioteca para gerar números aleatórios

public class Exercicio10 {
    public static void main(String[] args) {
        Random rand = new Random();
        // vetor de 10 posições
        int[] vetor = new int[10];

        // preenchendo com valores aleatórios de 0 a 99
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = rand.nextInt(100);
        }
        // imprime antes da ordenação
        System.out.println("Vetor original:");
        for (int v : vetor) {
            System.out.print(v + " ");
        }
        // ordenando em ordem crescente
        Arrays.sort(vetor);
        // imprime depois da ordenação
        System.out.println("\n\nVetor ordenado:");
        for (int v : vetor) {
            System.out.print(v + " ");
        }
    }
}

