package Array;

import java.util.Scanner;

public class Exemplo02 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String [] nomes = new String[5];

        for (int i = 0; i<nomes.length; i++){
            System.out.println("Digite um nome: ");
            nomes[i] = in.nextLine();
        }
    }
}
