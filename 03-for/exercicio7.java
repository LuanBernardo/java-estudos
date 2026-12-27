import java.util.Locale;
import java.util.Scanner;

public class exercicio7 {
    public static void main(String[] args) {
        // Mostra todos os divisores de N.
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(); //6
        int divisores = 0;

        for (int i = 1; i <= N; i++) {
            divisores = N % i;
            if (divisores == 0) {
                System.out.println(i);
            }

        }
        sc.close();
    }
}