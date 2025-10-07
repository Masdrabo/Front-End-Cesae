package FichaPratica02;

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

double num1, num2, soma, subtracao, multi, divisao;

        System.out.print("Por favor introduza numero 1: ");
        num1 = Input.nextDouble();

        System.out.print("Por favor introduza numero 2: ");
        num2 = Input.nextDouble();

        soma = num1 + num2;
        subtracao = num1 - num2;
        multi = num1 * num2;
        divisao = num1 / num2;

        String opcao;

        System.out.println("Por favor introduza a opcao aritmetica usando os simbolos matematicos (+,-,*,/): ");
        opcao = Input.next();

        switch (opcao) {

            case "+" :
                System.out.println("soma =" + soma);
                break;

            case "-" :
                System.out.println("subtracao =" + subtracao);
                break;

            case "*" :
                System.out.println("multiplicacao =" + multi);
                break;

            case "/" :
                System.out.println("divisao =" + divisao);
                break;

            default:
                System.out.println("Operação não reconhecida:" + opcao);
                break;

        }
    }
}
