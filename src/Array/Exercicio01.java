package Array;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] x = new int[5];
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        for (int i = 0; i< x.length; i++){
            System.out.print("Digite um valor: ");
            x[i] = sc.nextInt();

            if(x[i] > maior){
                maior = x[i];
            }
            if(x[i] < menor){
                menor = x[i];
            }
        }
        System.out.println("Maior número digitado: " +maior);
        System.out.println("Menor numero digitado: " +menor );

    }
}
