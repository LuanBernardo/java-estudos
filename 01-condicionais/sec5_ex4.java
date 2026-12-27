import java.util.Scanner;

public class sec5_ex4 {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);
        int horaInicial;
        int horaFinal;
        int duracaoJogo;

        System.out.println("Informe a hora inicial do jogo: ");
        horaInicial = sc.nextInt();

        System.out.println("Informe a hora final do jogo: ");
        horaFinal = sc.nextInt();

        if (horaInicial < horaFinal) {
            duracaoJogo = horaFinal - horaInicial;
        }
        else {
            duracaoJogo = 24 - horaInicial + horaFinal;
        }

        System.out.println("O JOGO DUROU " + duracaoJogo + " HORA(S)");

        sc.close();
    }
}
