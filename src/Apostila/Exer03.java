package Apostila;

import java.util.Scanner;

public class Exer03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b,c,x;
        double delta, raiz1, raiz2;

        System.out.print("Digite o valor de a: ");
        a = sc.nextInt();
        System.out.print("Digite o valor de b: ");
        b = sc.nextInt();
        System.out.print("Digite o valor de c: ");
        c = sc.nextInt();

        delta = (b * b) - (4 * a * c);

        if (a == 0){
            System.out.println("Não é uma equação de segundo grau");
        }
        else if (delta == 0){
            System.out.println("A equação não possui raiz real");
        }
        else if ( delta < 0){
            raiz1 = -b + Math.sqrt(delta) / (2 * a);
            System.out.println("Raiz = "+ raiz1);
        }
        else {
            raiz1 = (-b + Math.sqrt(delta)) / (2 * a);
            raiz2 = (-b - Math.sqrt(delta)) / (2 * a);
            System.out.println("Raiz = "+ raiz1 + " / " + raiz2);
        }


    }
}
