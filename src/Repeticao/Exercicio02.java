package Repeticao;

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador, resultado, valor;
        int resposta = 1;



        while (resposta == 1){
            System.out.print("Digite um número para a tabuada: ");
            valor = sc.nextInt();
            contador = 0; // colocar esse contador = 0 dentro no while afim dele poder executar o proximo bloco
            // de código na segunda o terceira vez que ele vier contando.

            while (contador <= 10){
            resultado = valor * contador;
            System.out.println(valor + "*" + contador + "=" + resultado );
            contador++;
            }

            System.out.println("Deseja fazer outra tabuada? ");
            System.out.print("Digite 1 para SIM, e 0 para NÃO: ");
            resposta = sc.nextInt();
        }
    }
}
