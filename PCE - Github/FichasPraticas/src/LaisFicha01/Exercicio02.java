package LaisFicha01;

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        double comissaoTotal = 0;
        double [] comissao = new double[12];

        for (int i =0; i < comissao.length; i++){


            System.out.println("Introduza comissao do mes " + (i + 1) +" :");
            comissao[i] = Input.nextDouble();
            comissaoTotal = comissaoTotal + comissao[i];
        }

        System.out.println("Total de comissões = " + comissaoTotal);
    }
}
