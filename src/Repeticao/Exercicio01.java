package Repeticao;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contador, valor, maior;

        maior = 0;
        contador = 1;

        while (contador <=15){
            System.out.print("Digite um valor: ");
            valor = sc.nextInt();
            if (contador == 1 || valor > maior ) {
                maior = valor;
            }
            contador++;
        }
        System.out.println("Maior número é  " + maior);


    }
}
