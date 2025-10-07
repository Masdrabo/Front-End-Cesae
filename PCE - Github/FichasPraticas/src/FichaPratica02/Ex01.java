package FichaPratica02;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int valor1, valor2;

        System.out.print("Introduza Valor1:");

        valor1 = Input.nextInt();

        System.out.print("Introduza Valor2:");

        valor2 = Input.nextInt();

        if (valor1>=valor2) {
            System.out.println("Maior: " + valor1);
        }
        else {
            System.out.println("Maior: " + valor2);
        }
    }
}
