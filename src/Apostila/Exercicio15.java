package Apostila;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");

        double valor, taxa, tempo, prestacao;

        System.out.print("Digite o valor da prestação em atraso: ");
        valor = sc.nextDouble();
        System.out.print("Digite a taxa da prestação em atraso: ");
        taxa = sc.nextDouble();
        System.out.print("Digite o tempo em meses da prestação em atraso: ");
        tempo = sc.nextDouble();

        prestacao = valor + (valor * (taxa/100)*tempo);

        System.out.println("O valor da prestação: "+ df.format(prestacao));
    }
}
