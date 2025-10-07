package FichaPratica02;

import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        // Mostrar o menor de tres numeros inteiros lidos;

        int num1, num2, num3;

        System.out.print("Introduza Numero 1: ");

        num1 = Input.nextInt();

        System.out.print("Introduza Numero 2: ");

        num2 = Input.nextInt();

        System.out.print("Introduza Numero 3: ");

        num3 = Input.nextInt();


        // fiquei aqui!!


        if (num1 < num2 && num1 < num3) {

            System.out.println("Numero menor: " + num1);
        }

        if (num2 < num1 && num2 < num3) {

            System.out.println("Numero menor: " + num2);
        }

        if (num3 < num1 && num3 < num2) {

            System.out.println("Numero menor: " + num3);
        }






    }
}
