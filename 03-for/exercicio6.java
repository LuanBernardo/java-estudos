import java.util.Locale;
import java.util.Scanner;

public class exercicio6 {
    public static void main(String[] args) {
        // Mostra cada número de 1 a N com seu quadrado e cubo.
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(); //5
        int quadrado = 0;
        int cubo = 0;
        for (int i = 1; i <= N; i++) {
            quadrado = i * i;
            cubo = i * i * i;
            System.out.printf("%d %d %d \n", i, quadrado, cubo);
        }
        sc.close();
    }
}