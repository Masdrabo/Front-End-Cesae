package FichaPratica02;

import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int numero;

        System.out.print("Por favor introduza um número inteiro: ");

        numero = Input.nextInt();

        if ( numero % 2 == 0) {

            System.out.println("O seu número é par");
        } else {

            System.out.println("O seu número é impar");
        }
    }
}
