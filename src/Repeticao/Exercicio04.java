import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double valor1, maior = 0, resultado1, resultado2;
        int contador, resposta;
        resposta = 1;

        while (resposta == 1){
            System.out.print("Digite o primeiro valor para a divisão: ");
            valor1 = sc.nextDouble();

            if (valor1 == 0 ){
                System.out.println("Não tem como dividir por zero");
            } else {
                contador = 1;
                while (contador <= 15){
                    resultado1 = valor1 / contador;
                    resultado2 = resultado1 + resultado1;
                    System.out.println("Resultado é : " + resultado2);
                    contador++;
                }

                // Aqui sim, verificamos se é o maior
                if (valor1 > maior) {
                    maior = valor1;
                    System.out.println("O maior número digitado foi: " + maior);

                }
            }

            System.out.println("Deseja fazer a conta novamente? ");
            System.out.print("Digite 1 para SIM e 2 para NÃO: ");
            resposta = sc.nextInt();
        }
            //errado
    }
}

