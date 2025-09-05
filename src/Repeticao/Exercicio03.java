package Repeticao;

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero, fatorial, i;
        int resposta = 1;
        i = 1;
        while (resposta == 1) {
            System.out.print("Digite um número inteiro positivo: ");
            numero = sc.nextInt();
            fatorial = 1;

            if (numero < 0) {
                System.out.println("Não existe fatorial de número negativo.");
            } else if (numero == 0) {
                System.out.println("O fatorial de 0 é 1.");
            } else {
                while (i <= numero) {
                    fatorial *= i;
                    i++;
                }
                System.out.println("O fatorial de " + numero + " é " + fatorial);
            }

            System.out.println("Quer fazer mais um fatorial?");
            System.out.print("Digite 1 para SIM e 0 para NÃO: ");
            resposta = sc.nextInt();
        }

    }
}
