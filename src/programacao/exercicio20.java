package programacao;

import java.util.Scanner;

public class exercicio20 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a distância em quilômetros: ");
        int km = entrada.nextInt();

        int metros = km * 1000;

        System.out.println("Distância em metros: " + metros);

        entrada.close();
    }
}
