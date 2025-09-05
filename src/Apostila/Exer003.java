package Apostila;

import java.util.Scanner;

public class Exer003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double compras, total, desconto;

        System.out.println("Digite o seu compra: ");
        compras = sc.nextDouble();

        if (compras > 1000){
            desconto = compras * 0.15;
            total = compras - desconto;
        }
        else{
            desconto = compras * 0.08;
            total = compras - desconto;
        }

        System.out.println("Valor do desconto: "+ desconto);
        System.out.println("Total da compra: " + total);

    }
}
