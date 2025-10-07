package FichaPratica01;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int valor1, valor2, valortemp;

        System.out.print("por favor introduza Valor1:");

        valor1 = Input.nextInt();

        System.out.print("por favor introduza Valor2:");

        valor2 = Input.nextInt();

        valortemp = valor2;

        valor2 = valor1;

        valor1 = valortemp;

        // valor1 = valor1 + valor2
        // valor2 = valor1 - valor2
        // valor1 = valor1 - valor2

        System.out.println("\nValor 1 = " + valor1);

        System.out.println("\nValor 2 = " + valor2);


    }
}
