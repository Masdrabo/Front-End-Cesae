package FichaPratica02;

import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int horas, minutos, horaf;

        System.out.print("Introduza as horas: ");
        horas = Input.nextInt();

        System.out.print("Introduza os minutos: ");
        minutos = Input.nextInt();

        horaf = horas%12;

        if (horas<=12) {

            System.out.println("Resultado =" + horas +":" + minutos + " AM");
        } else {

            System.out.println("Resultado =" + horaf + ":" + minutos + " PM");
        }
    }
}
