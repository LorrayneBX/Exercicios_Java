package Apostila;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");

        double cotacao, qtddolares, reais;

        System.out.println("Digite o valor do cotação do dolar: ");
        cotacao = sc.nextDouble();
        System.out.println("Digite a quantidade de dolares que você possui: ");
        qtddolares = sc.nextDouble();

        reais = cotacao * qtddolares;
        System.out.println("Valor do reais: " + df.format(reais));
    }
}
