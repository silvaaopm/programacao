package programacao;

import java.util.Scanner;

public class exercicio15 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = entrada.nextLine();

        System.out.print("Idade: ");
        int idade = entrada.nextInt();
        entrada.nextLine();

        System.out.print("Curso: ");
        String curso = entrada.nextLine();

        System.out.print("Altura: ");
        double altura = entrada.nextDouble();

        System.out.print("Média final: ");
        double media = entrada.nextDouble();

        System.out.print("Está matriculado (true/false): ");
        boolean matriculado = entrada.nextBoolean();

        System.out.println("\n--- Dados do Aluno ---");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Curso: " + curso);
        System.out.println("Altura: " + altura);
        System.out.println("Média: " + media);
        System.out.println("Matriculado: " + matriculado);

        entrada.close();
    }
}