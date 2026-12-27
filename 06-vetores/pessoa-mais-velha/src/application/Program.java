package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n;
        int personQuantity = 0;
        int olderPerson;
        String olderPersonName;
        System.out.print("Quantas pessoas voce vai digitar? ");
        n = sc.nextInt();

        int[] age = new int[n];
        String[] name = new String[n];
        olderPerson = age[0];
        olderPersonName = name[0];

        for (int i = 0; i < n; i++) {
            personQuantity += 1;
            System.out.printf("Dados da %da pessoa:\n", personQuantity);
            System.out.print("Nome: ");
            name[i] = sc.next();
            System.out.print("Idade: ");
            age[i] = sc.nextInt();

        }

        System.out.println();

        for (int i = 0; i < n; i++) {
            if (age[i] > olderPerson) {
                olderPerson = age[i];
                olderPersonName = name[i];
            }
        }
        System.out.println("PESSOA MAIS VELHA: " + olderPersonName);
        sc.close();
    }


}

