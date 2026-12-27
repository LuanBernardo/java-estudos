import java.util.Locale;
import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        // Média ponderada de três notas, com pesos 2, 3 e 5.
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        double a;
        double b;
        double c;
        double media = 0.0;

        for (int i = 0; i < N; i++) {
            a = sc.nextDouble();
            b = sc.nextDouble();
            c = sc.nextDouble();

            media = ((a * 2)  + (b * 3) + (c * 5)) / (2 + 3 + 5);
            System.out.printf(" %.1f\n", media);
        }
        sc.close();
    }
}