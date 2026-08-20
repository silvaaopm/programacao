package programacao;

import java.util.Scanner;

public class exercicio31 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o estoque: ");
        int estoque = entrada.nextInt();

        String situacao = (estoque < 5) ? "Estoque baixo" : "Estoque suficiente";

        System.out.println("Situação: " + situacao);

        entrada.close();
    }
}
