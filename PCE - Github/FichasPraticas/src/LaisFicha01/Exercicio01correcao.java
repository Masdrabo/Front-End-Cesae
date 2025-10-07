package LaisFicha01;

import java.util.Scanner;

public class Exercicio01correcao {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int [] gavetas = new int[10];



    // Ciclo para imprimir os valores guardados

        for (int i = 0; i < gavetas.length; i++){

            System.out.println("Na gaveta de posicao [ " + i + " ]: " + gavetas[i]);

        }
    }
}
