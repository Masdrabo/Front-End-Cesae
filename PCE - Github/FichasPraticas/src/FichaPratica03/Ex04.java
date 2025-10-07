package FichaPratica03;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int num = 0, numero;

        System.out.print("Por favor introduza um número: ");
        numero = Input.nextInt();

        while (num<= numero){

            System.out.println(num++);

        }
    }
}
