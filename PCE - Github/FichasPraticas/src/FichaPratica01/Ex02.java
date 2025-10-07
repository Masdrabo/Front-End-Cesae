package FichaPratica01;

import java.util.Scanner;

public class Ex02 {

    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int numero1;

        System.out.print("Introduz um numero inteiro:");

        numero1 = Input.nextInt();

        int numero2;

        System.out.print("Introduz outro numero inteiro:");

        numero2 = Input.nextInt();

        int soma;

        soma = numero1+numero2;

        System.out.println("Soma = " + soma);

        int subtracao;

        subtracao = numero1-numero2;

        System.out.println("Subtracao =" + subtracao);

        int multi;

        multi = numero1*numero2;

        System.out.println("Multiplicacao =" + multi);

        int divisao;

        divisao = numero1/numero2;

        System.out.println("Divisao =" + divisao);

    }
}
