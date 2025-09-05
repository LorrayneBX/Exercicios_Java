package GPT;

import java.util.Scanner;

public class Exer01GPT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int altura, base, area;

        System.out.print("Digite a altura do triangulo:");
        altura = sc.nextInt();
        System.out.print("Digite o base do triangulo:");
        base = sc.nextInt();

        area = base * altura/2;

        System.out.println("Essa é a area do triangulo:"+ area);

        //codigo correto
    }
}
