package programacao;

import java.util.Scanner;

public class exercicio35 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Nome do produto: ");
        String produto = entrada.nextLine();

        System.out.print("Valor unitário: ");
        double valorUnitario = entrada.nextDouble();

        System.out.print("Quantidade comprada: ");
        int quantidade = entrada.nextInt();

        System.out.print("Quantidade de parcelas: ");
        int parcelas = entrada.nextInt();

        double valorTotal = valorUnitario * quantidade;
        double valorParcela = valorTotal / parcelas;

        System.out.println("\n--- Compra Parcelada ---");
        System.out.println("Produto: " + produto);
        System.out.println("Valor unitário: R$ " + valorUnitario);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Valor total: R$ " + valorTotal);
        System.out.println("Parcelas: " + parcelas);
        System.out.println("Valor de cada parcela: R$ " + valorParcela);

        entrada.close();
    }
}