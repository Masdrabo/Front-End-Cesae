package LaisFicha01;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int [] numero = new int[10];

        System.out.println("Por favor introduza os seus numeros:");
        System.out.println("Introduza numero1");
        numero [0] = Input.nextInt();
        System.out.println("Introduza numero2");
        numero [1] = Input.nextInt();
        System.out.println("Introduza numero3");
        numero [2] = Input.nextInt();
        System.out.println("Introduza numero4");
        numero [3] = Input.nextInt();
        System.out.println("Introduza numero5");
        numero [4] = Input.nextInt();
        System.out.println("Introduza numero6");
        numero [5] = Input.nextInt();
        System.out.println("Introduza numero7");
        numero [6] = Input.nextInt();
        System.out.println("Introduza numero8");
        numero [7] = Input.nextInt();
        System.out.println("Introduza numero9");
        numero [8] = Input.nextInt();
        System.out.println("Introduza numero10");
        numero [9] = Input.nextInt();

        System.out.println("num1 =" + numero [0] + "\nnum2 = " + numero [1] + "\nnum3 = " + numero [2] + "\nnum4 = " + numero [3] + "\nnum5 = " + numero [4] + "\nnum6 = " + numero [5] + "\nnum7 = " + numero [6] + "\nnum8 = " + numero [7] + "\nnum9 = " + numero [8] + "\nnum10 = " + numero [9]);
    }
}
