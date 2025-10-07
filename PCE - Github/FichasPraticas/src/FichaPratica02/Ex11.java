package FichaPratica02;

import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        double saldo, movimento, resultado;

        System.out.print("Por favor introduza saldo: ");
        saldo = Input.nextDouble();

        System.out.print("Por favor introduza quantia a movimentar: ");
        movimento= Input.nextDouble();

        resultado = saldo + movimento;

        if (resultado >= 0) {

            System.out.println("Transação efectuada");
            saldo = resultado;

        } else {

            System.out.println("Operação Inválida. Saldo insuficiente.");
        }

        System.out.println("saldo atual: " + saldo);


    }
}
