package FichaPratica01;

import java.util.Scanner;

public class Ex01 {

    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);
// Identificacao de variaveis

        int num1;
        // quadro de interecao com o utlizador
        System.out.print("Introduz numero inteiro:");

// numero escolhido pelo utilizador
        num1 = Input.nextInt();

        int num2;

        System.out.print("Introduz outro numero:");

        num2 = Input.nextInt();

        int soma;

        soma = num1+num2;
// Exposicao do resultado da soma
        System.out.println("Soma= " + soma);

    }
}
