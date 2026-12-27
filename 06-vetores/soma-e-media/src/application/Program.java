package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos numeros voce vai digitar? ");
        int n  = sc.nextInt();
        double[] vetor = new double[n];

        for (int i = 0; i < vetor.length; i++) {
            System.out.print("Digite um numero: ");
            vetor[i] = sc.nextDouble();
        }

        System.out.print("VALORES = ");

        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + " ");
        }

        double sum = 0.0;
        for (int i = 0; i < vetor.length; i++) {
            sum += vetor[i];
        }

        System.out.println();
        System.out.printf("SOMA = %.2f \n", sum);

        double avg = sum / vetor.length;

        System.out.printf("AVERAGE = %.2f", avg);

        sc.close();

    }
}
