package DeepSeek;

import java.util.Scanner;

public class Exer03Deep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int idade, crianca, adolescente, adulto, idoso;

        System.out.print("Digite a idade: ");
        idade = sc.nextInt();

        if (idade >= 0 && idade <= 12 ){
            System.out.println("Criança");
        }
        else if (idade >= 13 && idade <=17){
            System.out.println("Adolescente");
        }
        else if (idade >= 18 && idade <= 59){
            System.out.println("Adulto");
        }
        else {
            System.out.println("Idoso");
        }

    }
}
