package programacao;
import java.util.Scanner;

public class exercicio3if {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a média final: ");
        double media = scanner.nextDouble();

        if (media >= 7.0) {
            System.out.println("Aluno aprovado!");
        }

        scanner.close();
    }
}