import java.util.Locale;
import java.util.Scanner;

public class sec5_ex8 {
    public static void main (String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double salario;
        double imposto;


        System.out.println("Informe o salario: ");
        salario = sc.nextDouble();


        if (salario >= 0.0 && salario <= 2000.00) {
            imposto = 0.0;
        }
        else if (salario > 2000.00 && salario <= 3000.0){
            imposto =  ((salario - 2000) * 0.08);
        }
        else if (salario > 3000.00 && salario <= 4500.0){
            imposto =  ((salario - 3000.00) * 0.18) + (1000.00 * 0.08);
        }
        else{
            imposto =  ((salario - 4500.00) * 0.28) + (1500.00 * 0.18) + (1000.00 * 0.08);
        }

        if (imposto == 0.0){
            System.out.println("Isento");
        }
        else {
            System.out.printf("R$: %.2f", imposto);
        }


        sc.close();
    }
}
