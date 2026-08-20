package programacao;

public class exercicio9 {

    public static void main(String[] args) {

        boolean possuiIngresso = true;
        boolean possuiDocumento = false;
        boolean acompanhanteMaiorIdade = true;

        boolean resultado1 = possuiIngresso && possuiDocumento;
        boolean resultado2 = possuiIngresso || possuiDocumento;
        boolean resultado3 = !possuiDocumento;
        boolean resultado4 = possuiIngresso && (possuiDocumento || acompanhanteMaiorIdade);
        boolean resultado5 = !(possuiIngresso && possuiDocumento);

        // && significa "E": as duas condições precisam ser verdadeiras.
        System.out.println("possuiIngresso && possuiDocumento: " + resultado1);

        // || significa "OU": pelo menos uma das condições precisa ser verdadeira.
        System.out.println("possuiIngresso || possuiDocumento: " + resultado2);

        // ! significa "NÃO": inverte o valor booleano.
        System.out.println("!possuiDocumento: " + resultado3);

        // Primeiro verifica o OU dentro dos parênteses e depois o E.
        System.out.println("possuiIngresso && (possuiDocumento || acompanhanteMaiorIdade): " + resultado4);

        // Os parênteses são calculados primeiro e o ! inverte o resultado.
        System.out.println("!(possuiIngresso && possuiDocumento): " + resultado5);
    }
}