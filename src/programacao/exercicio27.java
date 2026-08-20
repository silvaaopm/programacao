package programacao;

import java.util.Scanner;

public class exercicio27 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        boolean possuiCNH = true;
        boolean possuiCarro = false;
        boolean possuiDinheiro = true;

        System.out.println("possuiCNH && possuiCarro: " + (possuiCNH && possuiCarro));
        System.out.println("possuiCarro || possuiDinheiro: " + (possuiCarro || possuiDinheiro));
        System.out.println("!possuiCNH: " + (!possuiCNH));
        System.out.println("possuiCNH && possuiDinheiro: " + (possuiCNH && possuiDinheiro));
        System.out.println("!(possuiCarro || possuiDinheiro): " + (!(possuiCarro || possuiDinheiro)));

        entrada.close();
    }
}
