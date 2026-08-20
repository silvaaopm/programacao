package programacao;

import java.util.Scanner;

public class exercicio2if {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();

        if (numero > 0) {
            System.out.println("Número positivo.");
        }

        scanner.close();
    }
}