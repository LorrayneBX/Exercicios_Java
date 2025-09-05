package GPT;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Exer03GPT {
    public static void main(String[] args) {
        DecimalFormat df = new DecimalFormat("0.00");
        Scanner sc = new Scanner(System.in);

        int a, b,c, nulo, branco,total;
        double  validos, centoA, centoB, centoC, centoNulo, centoBranco;

        System.out.print("Digite quantas pessoas votaram no candidato A: ");
        a = sc.nextInt();
        System.out.print("Digite quantas pessoas no candidato B: ");
        b = sc.nextInt();
        System.out.print("Digite quantas pessoas no candidato C: ");
        c = sc.nextInt();
        System.out.print("Digite quantas pessoas votam nulo: ");
        nulo = sc.nextInt();
        System.out.print("Digite quantas pessoas votam branco: ");
        branco = sc.nextInt();

        total = a+b+c+nulo+branco;
        centoA = (double) a/total * 100;
        centoB = (double) b / total * 100;
        centoC = (double) c / total * 100;
        centoNulo = (double) nulo / total * 100;
        centoBranco = (double) branco / total *100;
        validos = (double) (a + b + c) / total*100;

        System.out.println("Total de votantes: " + total);
        System.out.println("Votos válidos : " + validos);
        System.out.println("Percentual de votos do candidato A: " + df.format(centoA));
        System.out.println("Percentual de votos do candidato B: " + df.format(centoB));
        System.out.println("Percentual de votos do candidato C: " + df.format(centoC));
        System.out.println("Percentual de votos nulos: " + df.format(centoNulo));
        System.out.println("Percentual de votos brancos: " + df.format(centoBranco));




    }
}
