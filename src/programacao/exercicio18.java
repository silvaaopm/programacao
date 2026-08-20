package programacao;

import java.util.Scanner;

public class exercicio18 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        double n1 = entrada.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double n2 = entrada.nextDouble();

        System.out.print("Digite a terceira nota: ");
        double n3 = entrada.nextDouble();

        double soma = n1 + n2 + n3;
        double media = soma / 3;

        System.out.println("Soma das notas: " + soma);
        System.out.println("Média final: " + media);

        entrada.close();
    }
}