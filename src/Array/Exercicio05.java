package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] x = new int[10];

        // Leitura dos valores
        for (int i = 0; i < x.length; i++) {
            System.out.print("Digite um valor: ");
            x[i] = sc.nextInt();
        }
        //Impressão dos numeros digitados first
        System.out.println("Array original: " + Arrays.toString(x));

        // Inversão do vetor
        for (int i = 0; i < x.length / 2; i++) {
            int j = x[i];
            x[i] = x[x.length - 1 - i];
            x[x.length - 1 - i] = j;
        }
        //impressão dos numeros invertidos
        System.out.println("Array invertido: " + Arrays.toString(x));
    }
}
