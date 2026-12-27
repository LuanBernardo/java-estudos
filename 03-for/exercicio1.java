import java.util.Locale;
import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {
        // Mostra os números ímpares de 1 até X.

        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();


        for (int i = 1; i <= x; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }

        }
        sc.close();
    }
}