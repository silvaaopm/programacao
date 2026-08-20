package programacao;

import java.util.Scanner;

public class exercicio29 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String produto = "Notebook";
        double preco = 3500.00;
        int estoque = 18;

        System.out.println("Produto: " + produto);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Estoque: " + estoque + " unidades");

        entrada.close();
    }
}