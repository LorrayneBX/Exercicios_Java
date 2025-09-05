package Apostila;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");

        double volume, altura, raio;

        System.out.print("Digite o valor do raio: ");
        raio = sc.nextDouble();
        System.out.print("Digite o valor do altura: ");
        altura = sc.nextDouble();

        volume = Math.PI * Math.pow(raio,2) * altura;

        System.out.println("Esse é o volume da lata de oleo: "+ df.format(volume));
    }
}
