package Repeticao;

import java.util.Scanner;

public class Exercicio002 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int valor, tabuada, contador, resposta;
        resposta = 1;


        while (resposta ==1){
            System.out.print("Insira o valor para a  tabuada: ");
            valor = sc.nextInt();
            contador = 0;
            while (contador <=10){
                tabuada = valor * contador;
                contador++;
                System.out.println("Sua tabuada: " +  tabuada);
            }
            System.out.println("Deseja fazer outra tabuada?");
            System.out.print("Digite 1 para SIM e 0 para NÃO: ");
            resposta = sc.nextInt();
        }
    }
}
