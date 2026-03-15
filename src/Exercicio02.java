//Nome: Lucas Riazzi Silva Oliveira
//Matrícula: 1261944618

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int dividendo;
        int divisor;

        System.out.print("\nPrograma para calcular o resto da divisão\n");
        System.out.println();

        System.out.print("Digite o primeiro número: ");
        dividendo = entrada.nextInt();
        System.out.println();

        System.out.print("Digite o segundo número: ");
        divisor = entrada.nextInt();
        System.out.println();

        int resto = dividendo % divisor;

        System.out.println("\n O resto da divisão de " + dividendo + " " + "por"  +  " " + divisor + " " +  "é:" + " " + resto );

        entrada.close();
    }
}