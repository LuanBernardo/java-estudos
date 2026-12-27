package application;

import entities.Individuals;
import entities.LegalEntities;
import entities.TaxPayers;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<TaxPayers> listTaxPayers = new ArrayList<>();

        System.out.print("Enter the number of tax payers: ");
        int numTaxPayers = sc.nextInt();

        for (int i = 1; i <= numTaxPayers; i++) {
            System.out.println("Tax payer #" + i + " data: ");
            System.out.print("Individual or company (i/c)? ");
            char typePayer = sc.next().charAt(0);
            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Annual income: ");
            double annualIncome = sc.nextDouble();
            if (typePayer == 'i') {
                System.out.print("Health expenditures: ");
                double healthCareSpending = sc.nextDouble();
                listTaxPayers.add(new Individuals(name, annualIncome, healthCareSpending));
            } else if (typePayer == 'c') {
                System.out.print("Number of employees: ");
                int numberOfEmployees = sc.nextInt();
                listTaxPayers.add(new LegalEntities(name, annualIncome, numberOfEmployees));
            }
        }

        System.out.println();
        System.out.println("TAXES PAID: ");
        double totalTaxes = 0.0;
        for (TaxPayers taxPayer : listTaxPayers) {
            System.out.println(taxPayer.getName() + " $ " + (String.format("%.2f", taxPayer.tax())));
            totalTaxes += taxPayer.tax();
        }

        System.out.println();
        System.out.println("TOTAL TAXES: $ " + String.format("%.2f", totalTaxes));

        sc.close();

    }
}
