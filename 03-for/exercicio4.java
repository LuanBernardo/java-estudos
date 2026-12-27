import java.util.Locale;
import java.util.Scanner;

public class exercicio4 {
    public static void main(String[] args) {
        // Divide pares de números e avisa quando o divisor é zero.
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int a;
        int b;
        double resultado;

        for (int i = 0; i < N; i++) {
            a = sc.nextInt();
            b = sc.nextInt();
            if (b == 0) {
                System.out.println("divisao impossivel");
            } else {
                resultado = (double) a / b;
                System.out.printf(" %.1f\n", resultado);
            }
        }
        sc.close();
    }
}