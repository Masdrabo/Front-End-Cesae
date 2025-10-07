package FichaPratica03;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int num1, num2;

        System.out.println("Introduza um numero de inicio: ");
        num1 = Input.nextInt();

        System.out.println("Introduza um numero de fim: ");
        num2 = Input.nextInt();

        while (num1<=num2){

            System.out.println(num1);

            num1++;


        }
    }
}
