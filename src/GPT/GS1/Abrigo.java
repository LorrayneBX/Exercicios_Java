package GPT.GS1;

import java.util.Scanner;

public class Abrigo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String continuar = "sim";
        int abrigo, pessoas, capacidadeMax, kits;

        while (continuar.equalsIgnoreCase("sim")){

            System.out.println("Escolha os abrigos abaixo");
            System.out.println("1 - Hospital");
            System.out.println("2 - Escola");
            System.out.println("3 - Igreja");
            System.out.println("4 - Ginásio");
            System.out.print("Digite o número respectivo do abrigo: ");
            abrigo = sc.nextInt();

            switch (abrigo){
                case 1:
                    System.out.println("Abrigo escolhido: HOSPITAL");
                    break;
                case 2:
                    System.out.println("Abrigo escolhido: ESCOLA");
                    break;
                case 3:
                    System.out.println("Abrigo escolhido: IGREJA");
                    break;
                case 4:
                    System.out.println("Abrigo escolhido: GINÁSIO");
                    break;
                default:
                    System.out.println("Valor invalido");
                    break;
            }

            System.out.print("Digite o número de pessoas no abrigo: ");
            pessoas = sc.nextInt();
            System.out.print("Digite a Capacidade Maxima do abrigo: ");
            capacidadeMax = sc.nextInt();
            System.out.print("Digite a quantidade de kits do abrigo: ");
            kits = sc.nextInt();

            System.out.println("Status do abrigo: ");

            if (pessoas > capacidadeMax ){
                System.out.println("Abrigo Lotado");
            }
            else if (kits < pessoas){
                System.out.println("Abrigo com vagas, mas  recursos em nível crítico");
            }
            else {
                System.out.println("Abrigo com vagas e recursos");
            }

            System.out.println("Deseja procurar em outro abrigo?");
            System.out.print("Digite 'sim' para continuar e 'não' para sair da busca: ");
            continuar = sc.next();
        }
        System.out.println("Busca finalizada!");
    }
}
