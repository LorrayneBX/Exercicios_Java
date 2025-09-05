package GPT;

import java.util.Scanner;

public class Exer02GPT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int valor1, valor2, valor3, valor4;
        int soma, multiplicacao;

        System.out.println("Digite o 1º valor:");
        valor1 = sc.nextInt();
        System.out.println("Digite o 2º valor:");
        valor2 = sc.nextInt();
        System.out.println("Digite o 3º valor:");
        valor3 = sc.nextInt();
        System.out.println("Digite o 4º valor:");
        valor4 = sc.nextInt();

        multiplicacao = valor1 * valor3;
        soma = valor2 + valor4;

        System.out.println("Multiplicação do 1º valor e 3º valor:"+ multiplicacao);
        System.out.println("Soma do 2 valor e 4º valor:"+ soma);

        //código correto
    }
}
