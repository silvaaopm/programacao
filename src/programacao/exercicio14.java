package programacao;

import java.util.Scanner;

public class exercicio14 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String nome = "João";
        double salario = 2500.00;
        int tempoEmpresa = 6;

        double bonus = (tempoEmpresa >= 5) ? 500 : 0;

        double salarioFinal = salario + bonus;

        System.out.println("Nome: " + nome);
        System.out.println("Salário: R$ " + salario);
        System.out.println("Bônus: R$ " + bonus);
        System.out.println("Salário Final: R$ " + salarioFinal);

        entrada.close();
    }
}