package programacao;

import java.util.Scanner;

public class exercicio15if {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu peso em kg: ");
        double peso = scanner.nextDouble();

        System.out.print("Digite sua altura em metros: ");
        double altura = scanner.nextDouble();

        double imc = peso / (altura * altura);

        System.out.printf("IMC: %.2f%n", imc);

        if (imc < 18.5) {
            System.out.println("Magreza / Abaixo do peso");
        } else if (imc < 25.0) {
            System.out.println("Peso normal / Saudável");
        } else if (imc < 30.0) {
            System.out.println("Sobrepeso (Pré-obesidade)");
        } else if (imc < 35.0) {
            System.out.println("Obesidade Grau I");
        } else if (imc < 40.0) {
            System.out.println("Obesidade Grau II");
        } else {
            System.out.println("Obesidade Grau III (Grave)");
        }

        scanner.close();
    }
}