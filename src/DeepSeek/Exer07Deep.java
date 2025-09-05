package DeepSeek;

import java.util.Scanner;

public class Exer07Deep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int notas;

        System.out.println("Digite a sua nota: ");
        notas = sc.nextInt();

        if (notas > 100 || notas < 0){
            System.out.println("O valor deve ser entre  0 e 100");
        }
        else {
            if (notas >= 90 ) {
                System.out.println("Nota A");
            }
            else if (notas >= 80 ){
                System.out.println("Nota B");
            }
            else if (notas >= 70 ){
                System.out.println("Nota C");
            }
            else if ( notas >= 60 ){
                System.out.println("Nota D");
            }
            else {
                System.out.println("Nota F");
            }
        }
    }
}
