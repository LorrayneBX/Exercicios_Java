package DeepSeek;

import java.util.Scanner;

public class Exer05Deep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ano;

        System.out.print("Digite o ano: ");
        ano = sc.nextInt();

        if (ano % 4 ==0){
            System.out.println("Ano bissexto");
        }
        else if (ano % 100 != 0 || ano % 400 !=0 ){
            System.out.println("Ano não é bissexto");
        }
    }
}
