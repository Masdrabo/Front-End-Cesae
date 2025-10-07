package FichaPratica02;

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);


        // Salario até 15000 euros inclusive taxa de 20%
        //Acima de 15000 euros paga taxa de 30.

        double salario1, taxa;

        System.out.print("Introduza um salário:");

        salario1 = Input.nextDouble();


        if (salario1 <= 15000) {

            taxa = (salario1 * 0.2);
            System.out.println(" - Paga taxa de 20% :" + taxa + "euros");
        }

        else {

            taxa = (salario1 * 0.3);
            System.out.println( " - Paga taxa de 30% :" + taxa + "euros");
        }


    }
}
