package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos numeros voce vai digitar? ");
        int n = sc.nextInt();
        double[] num = new double[n];
        int positionNum = 0;


        for (int i = 0; i < n; i++) {
            System.out.print("Digite um numero: ");
            num[i] = sc.nextDouble();
        }


        double biggestNum = num[0];
        for (int i = 1; i < num.length; i++) {
            if (num[i] > biggestNum) {
                biggestNum = num[i];
                positionNum = i;
            }
        }

        System.out.println();
        System.out.println("MAIOR VALOR = " + biggestNum);
        System.out.println("POSICAO DO MAIOR VALOR = " + positionNum);


        sc.close();
    }
}
