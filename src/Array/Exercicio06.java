package Array;

import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos números terá o array? ");
        int n = sc.nextInt();
        int[] x = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Digite o " + (i+1) + "º número: ");
            x[i] = sc.nextInt();
        }
        boolean especial = true;
        // verifica pares adjacentes
        for (int i = 0; i < n - 1; i++) {
            if ((x[i] % 2 == 0 && x[i+1] % 2 == 0) ||
                    (x[i] % 2 != 0 && x[i+1] % 2 != 0)) {
                especial = false;
                break; // já pode parar
            }
        }
        // saída
        if (especial) {
            System.out.println("O array é especial!");
        } else {
            System.out.println("O array NÃO é especial.");
        }
    }
}
