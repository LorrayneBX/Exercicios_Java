package Array;

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String [] meses = {"Janeiro","Feveiro","Março","Abril",
                "Maio","Junho","Julho",
                "Agosto","Setembro","Outubro","Novembro",
                "Dezembro"};
        double soma = 0, media;
        double [] temp = new double[12];

        for (int i = 0; i <temp.length ; i++) {
            System.out.print("Digite a temperatura média de "+ meses[i] + ": ");
            temp[i] = sc.nextDouble(); //recebe valores digitados
            soma+= temp[i]; //soma todos
        }
        media = soma / temp.length; //calcula a média

        System.out.println("\nMeses com temperatura acima da média anual: ");
        for (int i = 0; i <temp.length ; i++) { //novo for
            if (temp[i]>media){ //se i de temp for maior q a média, imprime
                System.out.println(meses[i] + "--> " + temp[i]);
            }
        }
    }
}
