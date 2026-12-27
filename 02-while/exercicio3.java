import java.util.Locale;
import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        // Conta quantos clientes abasteceram cada combustível (1, 2 ou 3) até digitar 4.

        Scanner sc = new Scanner(System.in);
        int tipoCombustivel;
        int alcool = 0;
        int gasolina = 0;
        int diesel = 0;
        System.out.printf("Informe o tipo de combustivel: ");
        tipoCombustivel = sc.nextInt();

        while (tipoCombustivel != 4) {
            if (tipoCombustivel == 1) {
                alcool += 1;
            } else if (tipoCombustivel == 2) {
                gasolina += 1;
            } else if (tipoCombustivel == 3) {
                diesel += 1;
            }

            System.out.printf("Informe o tipo de combustivel: ");
            tipoCombustivel = sc.nextInt();
        }

        System.out.println("MUITO OBRIGADO");
        System.out.println("Alcool: " + alcool);
        System.out.println("Gasolina: " + gasolina);
        System.out.println("Diesel: " + diesel);

        sc.close();
    }
}