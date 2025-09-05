package DeepSeek;

import java.util.Scanner;

public class Exer01Deep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Double numero;

        System.out.print("Digite um número: ");
        numero = sc.nextDouble();

        if (numero >0){
            System.out.print("Número positivo");
        }
        else if (numero < 0){
            System.out.print("Numero negativo");
        }
        else{
            System.out.println("numero igual a zero");
        }
    }
}
