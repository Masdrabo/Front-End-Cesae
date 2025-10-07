package LaisFicha01;

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int [] elementos = new int[10];
        int maior = Integer.MAX_VALUE;

        for (int i = 0; i< elementos.length; i++){

            System.out.println("introduza o seu numero inteiro " + (i +1) + ":");
            elementos[i] = Input.nextInt();

            if (elementos[i]>maior){

                maior = elementos[i];
            }
        }
        System.out.println("ELemento maior é: " + maior);
    }
}
