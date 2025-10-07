package FichaPratica02;

import java.util.Scanner;

public class Ex15 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int num1, num2, num3;
        String opcao;


        System.out.print("Por favor introduza numero1 :");
        num1 = Input.nextInt();

        System.out.print("Por favor introduza numero2 :");
        num2 = Input.nextInt();

        System.out.print("Por favor introduza numero3 :");
        num3 = Input.nextInt();

        System.out.print("Introduza a ordem por que quer os numeros (C ou D)");
        opcao = Input.next();

        switch (opcao) {

            case "C":
                if (num1<num2 && num1<num3 && num2<num3) {

                    System.out.println("ordem: " + num1 + "<" + num2 + "<" + num3);
                }

                if (num1<num2 && num1<num3 && num3<num2) {

                    System.out.println("ordem: " + num1 + "<" + num3 + "<" + num2);
                }

                if (num2<num3 && num2<num1 && num3<num1) {

                    System.out.println("ordem: " + num2 + "<" + num3 + "<" + num1);
                }

                if (num2<num3 && num2<num1 && num1<num3) {

                    System.out.println("ordem: " + num2 + "<" + num1 + "<" + num3);
                }

                if (num3<num1 && num3<num2 && num1<num2) {

                    System.out.println("ordem: " + num3 + "<" + num1 + "<" + num2);
                }

                if (num3<num1 && num3<num2 && num2<num1) {

                    System.out.println("ordem: " + num3 + "<" + num2 + "<" + num1);
                }
                break;

            case "D":
                if (num1>num2 && num1>num3 && num2>num3) {

                    System.out.println("ordem: " + num1 + ">" + num2 + ">" + num3);
                }

                if (num1>num2 && num1>num3 && num3>num2) {

                    System.out.println("ordem: " + num1 + ">" + num3 + ">" + num2);
                }

                if (num2>num3 && num2>num1 && num3>num1) {

                    System.out.println("ordem: " + num2 + ">" + num3 + ">" + num1);
                }

                if (num2>num3 && num2>num1 && num1>num3) {

                    System.out.println("ordem: " + num2 + ">" + num1 + ">" + num3);
                }

                if (num3>num1 && num3>num2 && num1>num2) {

                    System.out.println("ordem: " + num3 + ">" + num1 + ">" + num2);
                }

                if (num3>num1 && num3>num2 && num2>num1) {

                    System.out.println("ordem: " + num3 + ">" + num2 + ">" + num1);
                }
                break;

        }


    }
}
