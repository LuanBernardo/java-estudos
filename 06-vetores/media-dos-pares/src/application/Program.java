package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n;
        int pairNumber = 0;
        int quantityNumber = 0;

        System.out.print("Quantos elementos vai ter o vetor? ");
        n = sc.nextInt();

        int[] intNumber = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Digite um numero: ");
            intNumber[i] = sc.nextInt();
            if (intNumber[i] % 2 == 0) {
                pairNumber = pairNumber + intNumber[i];
                quantityNumber = quantityNumber + 1;
            }
        }
        if (quantityNumber > 0) {
            double media = (double) pairNumber / quantityNumber;
            System.out.println("MEDIA DOS PARES = " + media);
        } else {
            System.out.println("NENHUM NUMERO PAR");
        }


        sc.close();
    }
}
