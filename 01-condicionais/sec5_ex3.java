import java.util.Scanner;

public class sec5_ex3 {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);
        int a;
        int b;

        System.out.println("Informe o primeiro numero: ");
        a = sc.nextInt();

        System.out.println("Informe o segundo numero: ");
        b = sc.nextInt();

        if ((b != 0 && a % b == 0) || (a != 0 && b % a == 0)) {
            System.out.println("Sao Multiplos");
        } else {
            System.out.println("Nao sao Multiplos");
        }

        sc.close();
    }
}
