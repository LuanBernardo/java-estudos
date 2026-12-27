package application;

import entities.Rent;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Rent[] room = new Rent[10];

        int n;
        System.out.print("How many rooms will be rented? ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Rent # " + (i) + ":");
            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.next();
            System.out.print("Room: ");
            int roomNumber = sc.nextInt();
            System.out.println();
            room[roomNumber] = new Rent(name, email);
        }

        System.out.println("Busy rooms:");
        for (int i = 0; i < 10; i++) {
            if (room[i] != null) {
                System.out.println(i + ": " + room[i]);
            }
        }

        sc.close();
    }
}
