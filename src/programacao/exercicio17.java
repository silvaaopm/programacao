package programacao;

import java.util.Scanner;

public class exercicio17 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Distância percorrida (km): ");
        double distancia = entrada.nextDouble();

        System.out.print("Litros consumidos: ");
        double litros = entrada.nextDouble();

        double consumoMedio = distancia / litros;
        double litrosPara100Km = 100 / consumoMedio;

        System.out.println("Consumo médio: " + consumoMedio + " km/l");
        System.out.println("Litros para 100 km: " + litrosPara100Km);

        entrada.close();
    }
}