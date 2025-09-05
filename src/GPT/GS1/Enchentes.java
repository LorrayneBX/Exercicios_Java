package GPT.GS1;

import java.util.Scanner;

public class Enchentes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String continuar = "sim";
        int bairro, nivelAgua;

        while (continuar.equalsIgnoreCase("sim")){

            System.out.println("Escolha municipio para monitoramento ");
            System.out.println("1 - Vila Velha");
            System.out.println("2 - Vitória");
            System.out.println(" 3 - Serra ");
            System.out.print("Digite o número correspondente do municipio: ");
            bairro = sc.nextInt();

            switch (bairro){
                case 1:
                    System.out.println("Vila Velha - RISCO ALTA, abaixo do nível do mar");
                    break;
                case 2:
                    System.out.println("Vitória - RISCO MÉDIO, região com alagamentos moderados");
                    break;
                case 3:
                    System.out.println("Serra - RISCO BAIXO, lugar elevado");
                    break;
                default:
                    System.out.println("Valor Inválido: seguirá como área padrão para monitoramento");
                    break;
            }

            System.out.print("Informe o nível atual da água (em centimetros): ");
            nivelAgua = sc.nextInt();

            if (nivelAgua <= 50){
                System.out.println("Status: NÍVEL SEGURO. Sem risco de alagamentos");
            }
            else if (nivelAgua <= 100){
                System.out.println("Status: ATENÇÃO. Monitoramento recomendado");
            }
            else if (nivelAgua <= 200){
                System.out.println("Status: ALERTA DE ENCHENTE. Prepare-se");
            }
            else{
                System.out.println("Status: EVACUAÇÃO IMEDIATA. Áreas já alagadas ");
            }

            System.out.println("Deseja continuar o monitoramento ?");
            System.out.println(" Digite  'sim' para continuar e 'não' para parar");
            continuar = sc.next();
        }

        System.out.println("Monitoramento terminou, fique Seguro!");
    }
}
