package Array;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");

        double nota;
        int total = 0;
        double [] x = new double [2];

        for (int i = 0; i < x.length;i++){
            System.out.println("Aluno: " + (i +1));
            nota = 0;

            for (int n = 1; n<5; n++){
                System.out.println("Nota " + n + "--> ");
                nota = nota + sc.nextDouble();
            }

            x[i] = nota/4;
            if (x[i] >= 6){
                total++;
            }
            System.out.println("");
        }

        System.out.println("\n Media dos alunos: ");
        for (int i = 0; i <x.length;i++){
            System.out.println("Aluno " + (i +1) + ": " + df.format(x[i]));
        }

        System.out.println("Total Alunos Aprovados: " + total);
    }
}
