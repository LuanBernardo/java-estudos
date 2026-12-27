package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = 0;

        double realNumberSum = 0.0;
        double media = 0.0;
        System.out.print("Quantos elementos vai ter o vetor? ");
        n = sc.nextInt();

        double[] realNumber = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Digite um numero: ");
            realNumber[i] = sc.nextDouble();
        }

        for (int i = 0; i < n; i++) {
            realNumberSum = realNumberSum + realNumber[i];
        }
        media = realNumberSum / n;

        System.out.println();
        System.out.printf("MEDIA DO VETOR = %.3f\n", media);
        System.out.println("ELEMENTOS ABAIXO DA MEDIA:");
        for (int i = 0; i < n; i++) {
            if (realNumber[i] < media) {
                System.out.println(realNumber[i]);
            }
        }


        sc.close();
    }
}
