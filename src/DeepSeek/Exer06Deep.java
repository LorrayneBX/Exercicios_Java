package DeepSeek;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Exer06Deep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");
       double peso, altura, imc;

        System.out.print("Digite seu peso: ");
        peso = sc.nextDouble();
        System.out.print("Digite sua altura: ");
        altura = sc.nextDouble() / 100;

        imc = peso / (altura * altura);

        if (imc < 18.5){
            System.out.println("Abaixo do peso");
        }
        else if (imc < 25){
            System.out.println("Peso normal");
        }
        else if (imc < 30){
            System.out.println("Sobrepeso");
        }
        else{
            System.out.println("Obeso");
        }
        System.out.println("IMC: " + df.format(imc));
    }
}
