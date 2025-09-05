package Array;

import java.util.Scanner;

public class Eexrcicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos números terá o array? ");
        int n = sc.nextInt();
        int[] x = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Digite o " + (i+1) + "º número: ");
            x[i] = sc.nextInt();
        }

        int grau = 0;
        // percorre cada número e conta quantas vezes aparece
        for (int i = 0; i < n; i++) {
            int cont = 0;
            for (int j = 0; j < n; j++) {
                if (x[i] == x[j]) {
                    cont++;
                }
            }
            if (cont > grau) {
                grau = cont;
            }
        }
        System.out.println("O grau do array é: " + grau);
    }
}
