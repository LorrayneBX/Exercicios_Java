package GPT;

import java.util.Scanner;

public class Exer05GPT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int valor1, valor2, valor3;
        System.out.println("Digite valor 1: ");
        valor1 = sc.nextInt();
        System.out.println("Digite valor 2: ");
        valor2 = sc.nextInt();
        System.out.println("Digite valor 3: ");
        valor3 = sc.nextInt();

        if (valor1 == valor2 && valor2 == valor3){
            System.out.println("V");
        }
    }
}
