package programacao;

import java.util.Scanner;

public class exercicio23 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite x: ");
        int x = entrada.nextInt();

        System.out.print("Digite y: ");
        int y = entrada.nextInt();

        int divisaoInteira = x / y;
        double divisaoReal = (double) x / y;

        System.out.println("Divisão inteira: " + divisaoInteira);
        System.out.println("Divisão real: " + divisaoReal);

        entrada.close();
    }
}