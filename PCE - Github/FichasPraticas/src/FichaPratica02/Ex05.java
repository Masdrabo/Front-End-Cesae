package FichaPratica02;

import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int num1, num2;

        System.out.print("Introduza um número: ");

        num1 = Input.nextInt();

        System.out.print("Introduza outro número: ");

        num2 = Input.nextInt();

        if (num1 < num2) {

            System.out.println( num1 + "    " + num2);
        }

        if (num1 > num2) {

            System.out.println( num2 + "    " + num1);
        }

        if (num1 == num2) {

            System.out.println("Ambos os números são iguais de valor: " + num1);
        }

    }
}
