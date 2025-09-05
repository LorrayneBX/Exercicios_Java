package Array;

import java.util.Random;

public class Exercicio08 {
    public static void main(String[] args) {
        Random rand = new Random();
        int[] vetor = new int[10];

        for (int i = 0; i < vetor.length; i++) {
            int num = rand.nextInt(100); // gera número entre 0 e 99
            boolean repetido = false;
            // verifica se já existe no vetor
            for (int j = 0; j < i; j++) {
                if (vetor[j] == num) {
                    repetido = true;
                    break;
                }
            }

            if (repetido) {
                i--; // volta o índice pra tentar de novo na próxima iteração
            } else {
                vetor[i] = num; // armazena o número válido
            }
        }
        // imprime o vetor
        System.out.println("Vetor de números aleatórios sem duplicados:");
        for (int n : vetor) {
            System.out.print(n + " ");
        }
    }
}


