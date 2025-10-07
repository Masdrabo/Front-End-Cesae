package FichaPratica01;

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int largura;

        System.out.print("Introduza a largura:");

        largura = Input.nextInt();

        int comprimento;

        System.out.print("Introduza o comprimento:");

        comprimento = Input.nextInt();

        int area;

        area = largura*comprimento;

        System.out.println("Area = " + area + "m.");

        int perimetro;

        perimetro = (2*largura)+(2*comprimento);

        System.out.println("Perimetro =" + perimetro + "m2.");
    }
}
