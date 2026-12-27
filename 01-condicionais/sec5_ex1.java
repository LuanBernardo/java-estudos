import java.util.Scanner;

public class sec5_ex1 {
    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);
        int entrada;

        System.out.println("Informe o numero: ");
        entrada = sc.nextInt();

        if (entrada < 0){
            System.out.println("NEGATIVO");
        }
        else if (entrada >= 0) {
            System.out.println("NAO NEGATIVO");
        }

        sc.close();
    }
}
