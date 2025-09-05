package Repeticao;

import java.util.Scanner;

public class Exercicio001 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero, maior,contador;
      contador = 1;
      maior = Integer.MIN_VALUE;

      while (contador <= 5){
          System.out.print("Digite um numero: ");
          numero = sc.nextInt();

          if(numero > maior){
              maior = numero;
          }
          contador++;
      }
        System.out.println("O maior numero digitado foi: "+ maior);
    }
}
