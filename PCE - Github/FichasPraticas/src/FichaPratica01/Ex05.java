package FichaPratica01;

import java.util.Scanner;

public class Ex05 {

    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        double valor1, valor2, valor3, mediaritm, mediapond;

        System.out.print("Introduza Valor1:");

        valor1 = Input.nextDouble();

        System.out.print("Introduza Valor2:");

        valor2 = Input.nextInt();

        System.out.print("Introduza Valor3:");

        valor3 = Input.nextDouble();

        mediaritm = (valor1+valor2+valor3)/3;

        System.out.println("\nMédia Aritmética = " + mediaritm);

        mediapond = (0.20 * valor1) + (0.30 * valor2) + (0.50 * valor3);

        System.out.println("\nMédia Ponderada = " + mediapond);



    }
}
