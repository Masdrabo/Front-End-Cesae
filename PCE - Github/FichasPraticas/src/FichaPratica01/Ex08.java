package FichaPratica01;

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        // Escrever programa que calcule em formato hh:mm:ss de um album com 5 cançoes.

        int min1, min2, min3, min4, min5, seg1, seg2,seg3, seg4, seg5, segtotais, mintotais, hortotais, segundos, minutos;

        System.out.print("Introduza os minutos da canção 1:");

        min1 = Input.nextInt();

        System.out.print("Introduza os segundos da canção 1:");

        seg1 = Input.nextInt();

        System.out.print("Introduza os minutos da canção 2:");

        min2 = Input.nextInt();

        System.out.print("Introduza os segundos da canção 2:");

        seg2 = Input.nextInt();

        System.out.print("Introduza os minutos da canção 3:");

        min3 = Input.nextInt();

        System.out.print("Introduza os segundos da canção 3:");

        seg3 = Input.nextInt();

        System.out.print("Introduza os minutos da canção 4:");

        min4 = Input.nextInt();

        System.out.print("Introduza os segundos da canção 4:");

        seg4 = Input.nextInt();

        System.out.print("Introduza os minutos da canção 5:");

        min5 = Input.nextInt();

        System.out.print("Introduza os segundos da canção 5:");

        seg5 = Input.nextInt();

        // Calcular os segundos totais do album

        segtotais = 60*min1 + seg1 + 60*min2 + seg2 + 60*min3 + seg3 + 60*min4 + seg4 + 60*min5 + seg5;

        segundos = segtotais % 60;

        mintotais = segtotais / 60;

        minutos = mintotais % 60;

        hortotais = mintotais / 60;

        System.out.println("\nDuração Total do Album: " + hortotais + ":" + minutos+ ":" + segundos);












    }
}
