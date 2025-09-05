package Apostila;

import java.util.Scanner;

public class Exer02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int prova1, prova2, trab1, trab2, trab3;
        double mediap, mediat, mediaf;

        System.out.print("Digite nota prova1: ");
        prova1 = sc.nextInt();
        System.out.print("Digite nota prova2: ");
        prova2 = sc.nextInt();
        System.out.print("Digite nota trab1: ");
        trab1 = sc.nextInt();
        System.out.print("Digite nota trab2: ");
        trab2 = sc.nextInt();
        System.out.print("Digite nota trab3: ");
        trab3 = sc.nextInt();

        mediap = (prova1 + prova2) / 2;
        mediat = ( trab1 + trab2 + trab3) / 3;
        mediaf = (mediap * 0.70)  + (mediat * 0.30);

        if ( mediaf >= 6){
            System.out.println("Aprovado com sucesso!");
        }
        else if (mediaf >= 4){
            System.out.println("Exame");
        }
        else {
            System.out.println("Reprovado");
        }
    }
}
