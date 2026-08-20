package programacao;

import java.util.Scanner;

public class exercicio21 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a nota (double): ");
        double nota = entrada.nextDouble();

        int notaInt = (int) nota;
        double notaConvertida = (double) notaInt;

        System.out.println("Nota original: " + nota);
        System.out.println("Nota convertida para int: " + notaInt);
        System.out.println("Int convertido novamente para double: " + notaConvertida);

        entrada.close();
    }
}
