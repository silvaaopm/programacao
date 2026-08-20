package programacao;

import java.util.Scanner;

public class exercicio30 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String funcionario = "Carlos";
        String cargo = "Analista";
        double salario = 4200.00;

        System.out.println("Funcionário: " + funcionario);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: R$ " + salario);

        entrada.close();
    }
}