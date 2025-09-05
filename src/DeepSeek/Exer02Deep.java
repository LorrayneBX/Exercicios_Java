package DeepSeek;

import java.util.Scanner;

public class Exer02Deep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int valor1, valor2;

        System.out.print("Digite o número 1: ");
        valor1 = sc.nextInt();
        System.out.print("Digite o numero 2: ");
        valor2 = sc.nextInt();

        if (valor1 > valor2){
            System.out.println("O maior número é: "+ valor1);
        }
        else if (valor1< valor2){
            System.out.println("O maior número é: " + valor2);
        }
        else {
            System.out.println("Os números são iguais");
        }
    }
}
