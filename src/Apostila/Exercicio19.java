package Apostila;

import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int quadrado1, quadrado2, quadrado3;
        int resultado;

        System.out.println("Digite o valor do quadrado 1: ");
        quadrado1 = sc.nextInt();
        System.out.println("Digite o valor do quadrado 2: ");
        quadrado2 = sc.nextInt();
        System.out.println("Digite o valor do quadrado 3: ");
        quadrado3 = sc.nextInt();

        resultado = quadrado1 * quadrado1 + quadrado2 * quadrado2 + quadrado3 * quadrado3;

        System.out.println("Resultado: " + resultado);
    }
}
