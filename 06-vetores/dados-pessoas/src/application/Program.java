package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n;
        int menQuantity = 0;
        int womenQuantity = 0;
        double womenHeight = 0.0;
        double minHeight, maxHeight;
        System.out.print("Quantas pessoas serao digitadas? ");
        n = sc.nextInt();

        char[] gender = new char[n];
        double[] height = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("Altura da %da pessoa: ", i + 1);
            height[i] = sc.nextDouble();
            System.out.printf("Genero da %da pessoa: ", i + 1);
            gender[i] = sc.next().charAt(0);
        }

        maxHeight = height[0];
        minHeight = height[0];
        for (int i = 1; i < n; i++) {
            if (height[i] > maxHeight) {
                maxHeight = height[i];
            } else if (height[i] < minHeight) {
                minHeight = height[i];
            }
        }

        for (int i = 0; i < n; i++) {
            if (gender[i] == 'F') {
                womenHeight += height[i];
                womenQuantity++;
            } else if (gender[i] == 'M') {
                menQuantity++;
            }
        }

        System.out.println();
        System.out.printf("Menor altura = %.2f\n", minHeight);
        System.out.printf("Maior altura = %.2f\n", maxHeight);
        if (womenQuantity > 0) {
            System.out.printf("Media das alturas das mulheres = %.2f\n", womenHeight / womenQuantity);
        } else {
            System.out.println("Nenhuma mulher informada");
        }
        System.out.printf("Numero de homens = %d\n", menQuantity);

        sc.close();
    }
}
