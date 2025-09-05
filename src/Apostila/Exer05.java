package Apostila;

import java.util.Scanner;

public class Exer05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int valor1, valor2, valor3, troca;

        System.out.println("Digite valor 1: ");
        valor1 = sc.nextInt();
        System.out.println("Digite valor 2: ");
        valor2 = sc.nextInt();
        System.out.println("Digite valor 3: ");
        valor3 = sc.nextInt();

        if (valor1 > valor2) {
            troca = valor1;
            valor1 = valor2;
            valor2 = troca;
        }
        if (valor1 > valor3){
            troca = valor1;
            valor1 = valor3;
            valor3 = troca;
        }
        if (valor2 > valor3){
            troca = valor2;
            valor2 = valor3;
            valor3 = troca;
        }

        System.out.println("Ordem crescente: " + valor1 + ", " + valor2 + ", " + valor3);

    }
}
