package Array;

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] x = new int[10];
        String par = "";
        String impar = "";

        for (int i = 0; i < x.length; i++){
            System.out.print("Digite um valor: ");
            x[i] = sc.nextInt();

            if (x[i] % 2 == 0){
                par += x[i] + " ";
            }
            else{
                impar += x[i] + " ";
            }
        }
        System.out.println("Números pares: " + par);
        System.out.println("Números impares: " + impar);
    }
}
