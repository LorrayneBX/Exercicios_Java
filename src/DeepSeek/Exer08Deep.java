package DeepSeek;

import java.util.Scanner;

public class Exer08Deep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int dom, seg, ter, qua, qui, sex, sab;
        int dia;

        dom = 1;
        seg = 2;
        ter = 3;
        qua = 4;
        qui = 5;
        sex = 6;
        sab = 7;

        System.out.println("Insira um número de 1 a 7: ");
        dia = sc.nextInt();

        if (dia < 7 || dia < 1){
            System.out.println(" O número deve estar entre 1 e 7: ");
        }
        System.out.println("Dia : " + dia);
    }
}
