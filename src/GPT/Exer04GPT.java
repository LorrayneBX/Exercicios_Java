package GPT;

import java.util.Scanner;

public class Exer04GPT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double taxa1, taxa2, taxa3, total,fixo;
        int diaria;
        taxa1= 15.50;
        taxa2 = 36.00;
        taxa3 = 58.00;
        fixo = 250.00;

        System.out.print("Digite o seu número de diárias: ");
        diaria = sc.nextInt();

        if (diaria > 15){
            total = diaria * (taxa1 + fixo) ;
        }
         else if (diaria == 15){
             total = diaria * (taxa2 + fixo) ;
        }
         else {
             total = diaria * (taxa3 + fixo);
        }
        System.out.println("Valor a pagar: "+ total);

    }
}
