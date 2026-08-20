package programacao;

import java.util.Scanner;

public class exercicio22 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a temperatura (double): ");
        double temperatura = entrada.nextDouble();

        int tempInt = (int) temperatura;
        double tempConvertida = (double) tempInt;

        System.out.println("Temperatura original: " + temperatura);
        System.out.println("Temperatura convertida para int: " + tempInt);
        System.out.println("Int convertido novamente para double: " + tempConvertida);

        entrada.close();
    }
}