package programacao;

public class exercicio5 {

    public static void main(String[] args) {

        double arroz = 27.90;
        double feijao = 9.80;
        double oleo = 8.50;

        double total = arroz + feijao + oleo;
        double media = total / 3;

        System.out.println("Arroz: R$ " + arroz);
        System.out.println("Feijão: R$ " + feijao);
        System.out.println("Óleo: R$ " + oleo);
        System.out.println("Valor total: R$ " + total);
        System.out.println("Valor médio dos produtos: R$ " + media);
    }
}
