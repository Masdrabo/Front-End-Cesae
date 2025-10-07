package FichaPratica02;

import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        int opcao;

        System.out.println("1, Criar");
        System.out.println("2, Atualizar");
        System.out.println("3, Eliminar");
        System.out.println("4, Sair");

        System.out.print("Selecione uma opcao: ");
        opcao = Input.nextInt();

        switch (opcao) {

            case 1:
                System.out.println("\nEscolheu Criar");
                break;

            case 2:
                System.out.println("\nEscolheu Atualizar");
                break;

            case 3:
                System.out.println("\nEscolheu Eliminar");
                break;

            case 4:
                break;

            default:
                System.out.println("\nopcao invalida, tente novamente");
        }
    }
}
