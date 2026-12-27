import java.util.Locale;
import java.util.Scanner;

public class exercicio5 {
    public static void main(String[] args) {
        // Calcula o fatorial de N.
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        long fatorial = 1;

        for (int i = 1; i <= N; i++) {
            if (N == 0) {
                System.out.println(fatorial);
            } else {
                fatorial = fatorial * i;
            }

        }
        System.out.println(fatorial);
        sc.close();
    }
}