package Array;

import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos funcionários a empresa tem? ");
        int n = sc.nextInt();
        sc.nextLine(); // consumir quebra de linha do nextInt()
        // arrays paralelos: um guarda nomes, outro guarda salários
        String[] nomes = new String[n];
        double[] salarios = new double[n];
        // preenchimento dos vetores
        for (int i = 0; i < n; i++) {
            System.out.print("Digite o nome do funcionário " + (i+1) + ": ");
            nomes[i] = sc.nextLine();

            System.out.print("Digite o salário de " + nomes[i] + ": ");
            salarios[i] = sc.nextDouble();
            sc.nextLine(); // consumir quebra de linha
        }
        double soma = 0;
        // soma dos salários
        for (int i = 0; i < n; i++) {
            soma += salarios[i];
        }
        double media = soma / n;
        // saída
        System.out.println("\n--- Folha de Pagamento ---");
        for (int i = 0; i < n; i++) {
            System.out.println(nomes[i] + " - R$ " + salarios[i]);
        }
        System.out.println("--------------------------");
        System.out.println("Total gasto: R$ " + soma);
        System.out.println("Média salarial: R$ " + media);
    }
}

