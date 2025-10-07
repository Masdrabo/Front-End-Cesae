package FichaPratica01;

import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        double preco1, preco2, preco3, valort;

        System.out.print("Indique o preço Artigo 1:");

        preco1 = Input.nextDouble();

        System.out.print("Indique o preço Artigo 2:");

        preco2 = Input.nextDouble();

        System.out.print("Indique o preço Artigo 3:");

        preco3 = Input.nextDouble();

        // valort (soma dos tres valores) com 10% de desconto total

        valort = (preco1 + preco2 + preco3) - ((preco1 + preco2 + preco3) * 0.10);

        System.out.println("\nValor a pagar: " + valort);






    }
}
