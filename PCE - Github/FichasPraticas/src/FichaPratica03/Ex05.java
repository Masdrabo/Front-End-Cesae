package FichaPratica03;

import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int numero, num=1;

        String mensagem;

        System.out.println("Por favor introduza um número: ");
        numero = Input.nextInt();

        System.out.println("Por favor escreva uma mensagem: ");

        Input.nextLine();
        mensagem = Input.nextLine();


        while (num <= numero){

            System.out.println(mensagem);

            num++;

        }
    }
}
