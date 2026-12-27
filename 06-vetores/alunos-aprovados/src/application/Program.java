package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n;
        double media;
        int studentOrder = 0;
        System.out.print("Quantos alunos serao digitados? ");
        n = sc.nextInt();

        String[] students = new String[n];
        double[] firstScore = new double[n];
        double[] secondScore = new double[n];

        for (int i = 0; i < n; i++) {
            studentOrder += 1;
            System.out.printf("Digite o nome, primeira e segunda nota do %do aluno:\n", studentOrder);
            sc.nextLine();
            students[i] = sc.nextLine();
            firstScore[i] = sc.nextDouble();
            secondScore[i] = sc.nextDouble();

        }

        System.out.println("Alunos Aprovados:");

        for (int i = 0; i < n; i++) {
            media = (firstScore[i] + secondScore[i]) / 2;
            if (media >= 6) {
                System.out.println(students[i]);
            }
        }

        sc.close();
    }
}
