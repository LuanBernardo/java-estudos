package application;

import java.util.Locale;
import java.util.Scanner;


// Altura média de N pessoas e porcentagem com menos de 16 anos.
public class program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        System.out.print("Quantas pessoas serao digitadas? ");
        int quantidadePessoa = sc.nextInt();

        String[] name = new String[quantidadePessoa];
        int[] age = new int[quantidadePessoa];
        double[] height = new double[quantidadePessoa];

        for (int i = 0; i < quantidadePessoa; i++) {
            int quantidade = 1;
            quantidade += i;
            System.out.println("Dados da " + quantidade + "a pessoa:");
            System.out.print("Nome: ");
            name[i] = sc.next();
            System.out.print("Idade: ");
            age[i] = sc.nextInt();
            System.out.print("Altura: ");
            height[i] = sc.nextDouble();

        }

        double heightSum = 0.0;
        for (int i = 0; i < quantidadePessoa; i++) {
            heightSum += height[i];
        }
        System.out.println();
        double heightAvg = heightSum / quantidadePessoa;
        System.out.printf("Altura média: %.2f\n", heightAvg);


        int underSixteen = 0;
        for (int i = 0; i < quantidadePessoa; i++) {
            if (age[i] < 16) {
                underSixteen += 1;
            }
        }
        double percentage = (double) underSixteen / quantidadePessoa * 100;
        System.out.printf("Pessoas com menos de 16 anos: %.1f%%\n", percentage);

        for (int i = 0; i < quantidadePessoa; i++) {
            if (age[i] < 16) {
                System.out.println(name[i]);
            }
        }


        sc.close();
    }

}


