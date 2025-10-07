package FichaPratica01;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        double raio;

        System.out.print("Por favor indique o raio em metros ");

        raio = Input.nextDouble();

        double pi;

        pi=3.1415;

        double area;

        area = raio*raio*pi;

        System.out.println("Area =" + area + "m2");

        double perimetro;

        perimetro = 2 * pi * raio;

        System.out.println("Perimetro =" + perimetro + "m");
    }
}
