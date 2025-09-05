package GPT.GS1;

import java.util.Scanner;

public class Barragem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String continuar = "sim";
        int barragem, nivelAtual, limiteAgua, pressaoAtual, limitePressao;
        limiteAgua = 550;
        limitePressao = 50;

        while (continuar.equalsIgnoreCase("sim")){

            System.out.println("Escolha uma das seguintes barragens: ");
            System.out.println("1 - Barragem do Norte");
            System.out.println("2 - Barragem do Vale Azul");
            System.out.println("3 - Barragem do Rio Claro");
            System.out.println("4 - Barragem do Horizonte");
            System.out.print("Escolha um número que represente uma das barragens: ");
            barragem = sc.nextInt();

            switch (barragem){
                case 1:
                    System.out.println("Barragem para Monitoramento: Barragem do Norte");
                    break;
                case 2:
                    System.out.println("Barragem para Monitoramento: Barragem do Vale Azul");
                    break;
                case 3:
                    System.out.println("Barragem para monitoramento: Barragem do Rio Claro");
                    break;
                case 4:
                    System.out.println("Barragem para monitoramento: Barragem do Horizonte");
                    break;
                default:
                    System.out.println("Valor inserido inválido");
                    break;
            }

            if (barragem < 1 || barragem > 4) {
                System.out.println("Barragem inválida. Retornando ao menu inicial.");
                continue;
            }

            System.out.print("Informe o nível atual de água em metros: ");
            nivelAtual = sc.nextInt();
            System.out.println("Infome a pressão atual na parede da barragem : ");
            pressaoAtual = sc.nextInt();

            if (nivelAtual > limiteAgua && pressaoAtual > limitePressao){
                System.out.println(" ALERTA MÁXIMO: Evacuação imediata");
            }
            else if (nivelAtual > limiteAgua || pressaoAtual > limitePressao){
                System.out.println("ALERTA DE RISCO: Continue o monitoramento e se prepare para evacuação");
            }
            else {
                System.out.println("SEGURO: Operação normal, barragem segura");
            }

            System.out.println("Deseja continuar o monitoramento?");
            System.out.print("Digite sim para continuar e não para parar: ");
            continuar = sc.next();
        }
        System.out.println("Monitoramento terminou, fique Seguro!");
    }
}
