package Apostila;

import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double volume, comprimento, largura, altura;

        System.out.println("Digite o comprimento do retangulo: ");
        comprimento = sc.nextDouble();
        System.out.println("Digite o largura do retangulo: ");
        largura = sc.nextDouble();
        System.out.println("Digite o altura do retangulo: ");
        altura = sc.nextDouble();

        volume = comprimento * largura * altura;

        System.out.println("Volume da retangulo: " + volume);
    }
}
