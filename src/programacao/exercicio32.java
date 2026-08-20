package programacao;

import java.util.Scanner;

public class exercicio32 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a média: ");
        double media = entrada.nextDouble();

        String resultado = (media >= 7) ? "Aprovado" : "Reprovado";

        System.out.println("Resultado: " + resultado);

        entrada.close();
    }
}