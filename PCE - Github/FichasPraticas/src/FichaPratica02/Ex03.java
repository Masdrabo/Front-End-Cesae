package FichaPratica02;

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        double salario, taxa;

        System.out.print("Por favor introduza um salário:");

        salario = Input.nextDouble();

        if (salario <= 15000) {

            taxa = (salario * 0.2);
            System.out.println(" - Paga taxa de 20% :" + taxa + "euros");
        }

        if (salario > 15000 && salario <= 20000) {

            taxa = (salario * 0.3);
            System.out.println(" - Paga taxa de 30% :" + taxa + "euros");
        }

        if (salario > 20000 && salario <= 25000) {

            taxa = (salario * 0.35);
            System.out.println(" - Paga taxa de 35% :" + taxa + "euros");

        }
        if (salario > 25000) {

            taxa = (salario * 0.4);
            System.out.println(" - Paga taxa de 40% :" + taxa + "euros");
        }
    }
}
