package FichaPratica02;

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        double nota1, nota2, nota3, media;

        System.out.print("Nota 1: ");

        nota1 = Input.nextDouble();

        System.out.print("Nota 2: ");

        nota2 = Input.nextDouble();

        System.out.print("Nota 3: ");

        nota3 = Input.nextDouble();



        media = nota1 * 0.25 + nota2 * 0.35 + nota3 * 0.40;

        if (media >= 9.5) {

            System.out.println("Aluno aprovado. Média ponderada de: " + media);
        } else {

            System.out.println("Aluno reprovado. Média ponderada de: " + media);
        }
    }
}
