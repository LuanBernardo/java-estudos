import java.util.Scanner;

public class sec5_ex5 {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);
        int codItem;
        int quantidade;
        double conta = 0;

        System.out.println("Informe o codigo do item: ");
        codItem = sc.nextInt();

        System.out.println("Informe quantos itens são: ");
        quantidade = sc.nextInt();

        if (codItem == 1) {
            conta = quantidade * 4.00;
        }
        else if (codItem == 2){
            conta = quantidade * 4.50;
        }
        else if (codItem == 3){
            conta = quantidade * 5.00;
        }
        else if (codItem == 4){
            conta = quantidade * 2.00;
        }
        else if (codItem == 5){
            conta = quantidade * 1.00;
        }

        System.out.printf("Total: R$%.2f", conta);

        sc.close();
    }
}
