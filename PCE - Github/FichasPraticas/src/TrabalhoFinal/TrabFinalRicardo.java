package TrabalhoFinal;

import java.util.Scanner;

public class TrabFinalRicardo{
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);

        // Declaração de variáveis inicialmente necessarias:

        String user01, user02, user03, utilizador, password, pass01, pass02;


        // Loja 1 = (user01 + pass01) = verdade e Loja 2 = (user02 + pass02) = verdade

        // User03 e apenas uma forma diferente de escrever "SAIR", se bem que mais combinaçoes podiam ser feitas com letras maiusculas e minusculas.

        user01 = "Loja01";
        user02 = "Loja02";
        user03 = "SAIR";
        pass01 = "Vitor2025";
        pass02 = "Ricardo2025";

        // Variavel usada para as estruturas switch-break e contador para ciclos.
        int opcao, contador, quantidade;

        contador = 0;

        // Declaração de uma variavel em booleano:

        boolean loginCorrecto = false;
        // ou então trabalhá-la com variavel contador = 0 e depois alterar o valor da variavel para sair do ciclo.


        // Declaração de variaveis dos artigos e outras variaveis.
        // Artigos: Batatas, Cenouras, Morangos, abacaxi.
        // Stocks = 0 gramas
        int stockBatatas01, stockBatatas02, stockCenouras01, stockCenouras02, stockMorangos01, stockMorangos02, stockAbacaxi01, stockAbacaxi02;
        stockBatatas01 = 0;
        stockBatatas02 = 0;
        stockCenouras01 = 0;
        stockCenouras02 = 0;
        stockMorangos01 = 0;
        stockMorangos02 = 0;
        stockAbacaxi01 = 0;
        stockAbacaxi02 = 0;

        int codBatatas, codCenouras, codMorangos, codAbacaxi;
        String nomeBatatas, nomeCenouras, nomeMorangos, nomeAbacaxi, catBat, catCen, catMor, catAba;
        double precoBat, precoCen, precoMor, precoAba, total01, total02;

        codBatatas = 101;
        codCenouras = 102;
        codMorangos = 103;
        codAbacaxi = 104;
        precoBat = 0.69;
        precoCen = 1.19;
        precoMor = 3.99;
        precoAba = 4.99;

        // Em que as minhas variaveis total01 e total02 sao:
        // Estou a fazer  na equacao do total01 a conversão para Kg e multiplico pelo peso

        total02 = ((stockBatatas02 * precoBat) / 1000) + ((stockCenouras02 * precoCen) / 1000) + ((stockMorangos02 * precoMor) / 1000) + ((stockAbacaxi02 * precoAba) / 1000);
        total01 = ((stockBatatas01 * precoBat)/1000) + ((stockCenouras01 * precoCen)/1000) + ((stockMorangos01 * precoMor)/1000) + ((stockAbacaxi01 * precoAba)/1000);


        nomeBatatas = "Batatas";
        nomeCenouras = "Cenouras";
        nomeMorangos = "Morangos";
        nomeAbacaxi = "Abacaxi";
        catBat = "Alimentar";
        catCen = "Alimentar";
        catMor = "Alimentar";
        catAba = "Alimentar";

        System.out.println("Bem-Vindo");

        // Criação do Ciclo Login:

        while (!loginCorrecto) {

            System.out.println("Menu de Login");
            System.out.println("Introduza o nome de usuário");

            utilizador = Input.nextLine();

            System.out.println("Introduza a sua password");
            password = Input.nextLine();

            if (utilizador.equals(user03)) {

                loginCorrecto = true;
                System.out.println("Programa encerrado");
                System.exit(0);

            }

            contador = 0;

            while (contador == 0){

                if (utilizador.equals(user01) && password.equals(pass01)) {

                    System.out.println("Login Correcto!\nBem-Vindo à Loja 01\nCódigo/Nome/Preço/Categoria/Stock");
                    System.out.println(codBatatas + " / " + nomeBatatas + " / " + precoBat + " / " + catBat + " / " + stockBatatas01);
                    System.out.println(codCenouras + " / " + nomeCenouras + " / " + precoCen + " / " + catCen + " / " + stockCenouras01);
                    System.out.println(codMorangos + " / " + nomeMorangos + " / " + precoMor + " / " + catMor + " / " + stockMorangos01);
                    System.out.println(codAbacaxi + " / " + nomeAbacaxi + " / " + precoAba + " / " + catAba + " / " + stockAbacaxi01);
                    System.out.println("\nDigite a sua opção:\n1- Consultar Informações\n2- Adquirir\n3- Vender\n4- Transferir entre Lojas\n5- Calcular Total de Loja\n6- Calcular Total das Lojas\n7- Loja com mais valor\n8- Logout");

                    opcao = Input.nextInt();

                    switch (opcao) {
                        case 1:
                            System.out.println("Consulta de informações\nCodigo/Nome/Preço/Categoria/Stock\n");
                            System.out.println(codBatatas + " / " + nomeBatatas + " / " + precoBat + " / " + catBat + " / " + stockBatatas01);
                            System.out.println(codCenouras + " / " + nomeCenouras + " / " + precoCen + " / " + catCen + " / " + stockCenouras01);
                            System.out.println(codMorangos + " / " + nomeMorangos + " / " + precoMor + " / " + catMor + " / " + stockMorangos01);
                            System.out.println(codAbacaxi + " / " + nomeAbacaxi + " / " + precoAba + " / " + catAba + " / " + stockAbacaxi01);
                            break;

                        case 2:

                            System.out.println("Adquirir artigos\n1- Batatas\n2- Cenouras\n3- Morangos\n4- Abacaxi");

                            opcao = Input.nextInt();

                            switch (opcao) {
                                case 1:
                                    System.out.println("Introduza a quantidade de batatas em gramas");

                                    quantidade = Input.nextInt();

                                    stockBatatas01 = stockBatatas01 + quantidade;

                                    System.out.println("Stock de batatas em loja = "+stockBatatas01+" gramas.");
                                    break;
                                case 2:
                                    System.out.println("Introduza a quantidade de cenouras em gramas");

                                    quantidade = Input.nextInt();

                                    stockCenouras01 = stockCenouras01 + quantidade;

                                    System.out.println("Stock de cenouras em loja = "+stockCenouras01+" gramas.");
                                    break;
                                case 3:
                                    System.out.println("Introduza a quantidade de morangos em gramas");

                                    quantidade = Input.nextInt();

                                    stockMorangos01 = stockMorangos01 + quantidade;
                                    System.out.println("Stock de morangos em loja = "+stockMorangos01+" gramas.");
                                    break;
                                case 4:
                                    System.out.println("Introduza a quantidade de abacaxi em gramas");

                                    quantidade = Input.nextInt();

                                    stockAbacaxi01 = stockAbacaxi01 + quantidade;

                                    System.out.println("Stock de abacaxi em loja = "+stockAbacaxi01+" gramas.");
                                    break;
                            }
                            break;
                        case 3:

                            System.out.println("Vender artigos\n1- Batatas\n2- Cenouras\n3- Morangos\n4- Abacaxi");
                            opcao = Input.nextInt();


                            switch (opcao){
                                case 1:
                                    System.out.println("Introduza a quantidade de Batatas que quer vender em gramas");

                                    quantidade = Input.nextInt();

                                    if (quantidade<=stockBatatas01){

                                        stockBatatas01 = stockBatatas01 - quantidade;
                                        System.out.println("Vendeu com sucesso " + quantidade + "gramas de Batatas\nStock em loja = " + stockBatatas01 + "gramas");
                                    }
                                    System.out.println("Quantidade indisponivel em Stock");
                                    break;

                                case 2:
                                    System.out.println("Introduza a quantidade de Cenouras que quer vender em gramas");

                                    quantidade = Input.nextInt();

                                    if (quantidade<=stockCenouras01){

                                        stockCenouras01 = stockCenouras01 - quantidade;
                                        System.out.println("Vendeu com sucesso " + quantidade + "gramas de Batatas\nStock em loja = " + stockCenouras01 + "gramas");
                                    }
                                    System.out.println("Quantidade indisponivel em Stock");
                                    break;

                                case 3:
                                    System.out.println("Introduza a quantidade de Morangos que quer vender em gramas");

                                    quantidade = Input.nextInt();

                                    if (quantidade<=stockMorangos01){

                                        stockMorangos01 = stockMorangos01 - quantidade;
                                        System.out.println("Vendeu com sucesso " + quantidade + "gramas de Batatas\nStock em loja = " + stockMorangos01 + "gramas");
                                    }
                                    System.out.println("Quantidade indisponivel em Stock");
                                    break;

                                case 4:
                                    System.out.println("Introduza a quantidade de Abacaxi que quer vender em gramas");

                                    quantidade = Input.nextInt();

                                    if (quantidade<=stockAbacaxi01){

                                        stockAbacaxi01 = stockAbacaxi01 - quantidade;
                                        System.out.println("Vendeu com sucesso " + quantidade + "gramas de Batatas\nStock em loja = " + stockAbacaxi01 + "gramas");
                                    }
                                    System.out.println("Quantidade indisponivel em Stock");
                                    break;
                            }
                            break;


                        case 4:

                            System.out.println("transferir artigos para Loja 02\n1 - Batatas\n2 - Cenouras\n3 - Morangos\n4 - Abacaxi");
                            opcao = Input.nextInt();

                            switch (opcao){
                                case 1:
                                    System.out.println("Introduza quantidade de Batatas que quer transferir");
                                    quantidade = Input.nextInt();

                                    if (quantidade<=stockBatatas01){

                                        stockBatatas02 = stockBatatas02 + quantidade;
                                        stockBatatas01 = stockBatatas01 - quantidade;
                                    }
                                    System.out.println("Quantidade indisponivel em loja");
                                    break;

                                case 2:
                                    System.out.println("Introduza quantidade de Cenouras que quer transferir");
                                    quantidade = Input.nextInt();

                                    if (quantidade<=stockCenouras01){

                                        stockCenouras02 = stockCenouras02 + quantidade;
                                        stockCenouras01 = stockCenouras01 - quantidade;
                                    }
                                    System.out.println("Quantidade indisponivel em loja");
                                    break;

                                case 3:
                                    System.out.println("Introduza quantidade de Morangos que quer transferir");
                                    quantidade = Input.nextInt();

                                    if (quantidade<=stockMorangos01){

                                        stockMorangos02 = stockMorangos02 + quantidade;
                                        stockMorangos01 = stockMorangos01 - quantidade;
                                    }
                                    System.out.println("Quantidade indisponivel em loja");
                                    break;

                                case 4:
                                    System.out.println("Introduza quantidade de Abacaxi que quer transferir");
                                    quantidade = Input.nextInt();

                                    if (quantidade<=stockAbacaxi01){

                                        stockAbacaxi02 = stockAbacaxi02 + quantidade;
                                        stockAbacaxi01 = stockAbacaxi01 - quantidade;
                                    }
                                    System.out.println("Quantidade indisponivel em loja");
                                    break;
                            }
                            break;

                        case 5:

                            System.out.println("Total de Loja 01 =" + total01 + "Euros");

                            break;
                        case 6:
                            System.out.println("Total das Lojas =" + total01 + total02 + "Euros");

                            break;
                        case 7:
                            System.out.println("Loja com mais valor");

                            if (total01<total02){

                                System.out.println("A loja com mais valor é a Loja02 com " + total02 + "Euros");

                            } else if (total01>total02) {

                                System.out.println("A loja com mais valor é a Loja01 com " + total01 + "Euros");

                            } else if (total01==total02) {
                                System.out.println("Ambas as lojas tem o mesmo valor de" + total02 + "Euros");

                            }
                            break;
                        case 8:
                            System.out.println("Programa encerrado");
                            contador = 1;
                            Input.nextLine();
                            break;
                        default:
                            System.out.println("Escolheu outro número");
                            break;
                    }

                } else if (utilizador.equals(user02) && password.equals(pass02)) {

                    System.out.println("Login Correcto!\nBem-Vindo à Loja 02\nCódigo/Nome/Preço/Categoria/Stock");
                    System.out.println(codBatatas + " / " + nomeBatatas + " / " + precoBat + " / " + catBat + " / " + stockBatatas02);
                    System.out.println(codCenouras + " / " + nomeCenouras + " / " + precoCen + " / " + catCen + " / " + stockCenouras02);
                    System.out.println(codMorangos + " / " + nomeMorangos + " / " + precoMor + " / " + catMor + " / " + stockMorangos02);
                    System.out.println(codAbacaxi + " / " + nomeAbacaxi + " / " + precoAba + " / " + catAba + " / " + stockAbacaxi02);
                    System.out.println("\nDigite a sua opção:\n1- Consultar Informações\n2- Adquirir\n3- Vender\n4- Transferir entre Lojas\n5- Calcular Total de Loja\n6- Calcular Total das Lojas\n7- Loja com mais valor\n8- Logout");

                    opcao = Input.nextInt();

                    switch (opcao) {
                        case 1:
                            System.out.println("Consulta de informações\nCodigo/Nome/Preço/Categoria/Stock\n");
                            System.out.println(codBatatas + " / " + nomeBatatas + " / " + precoBat + " / " + catBat + " / " + stockBatatas02);
                            System.out.println(codCenouras + " / " + nomeCenouras + " / " + precoCen + " / " + catCen + " / " + stockCenouras02);
                            System.out.println(codMorangos + " / " + nomeMorangos + " / " + precoMor + " / " + catMor + " / " + stockMorangos02);
                            System.out.println(codAbacaxi + " / " + nomeAbacaxi + " / " + precoAba + " / " + catAba + " / " + stockAbacaxi02);
                            break;

                        case 2:

                            System.out.println("Adquirir artigos\n1- Batatas\n2- Cenouras\n3- Morangos\n4- Abacaxi");

                            opcao = Input.nextInt();

                            switch (opcao) {
                                case 1:
                                    System.out.println("Introduza a quantidade de batatas em gramas");

                                    quantidade = Input.nextInt();

                                    stockBatatas02 = stockBatatas02 + quantidade;

                                    System.out.println("Stock de batatas em loja = " + stockBatatas02 + " gramas.");
                                    break;
                                case 2:
                                    System.out.println("Introduza a quantidade de cenouras em gramas");

                                    quantidade = Input.nextInt();

                                    stockCenouras02 = stockCenouras02 + quantidade;

                                    System.out.println("Stock de cenouras em loja = " + stockCenouras02 + " gramas.");
                                    break;
                                case 3:
                                    System.out.println("Introduza a quantidade de morangos em gramas");

                                    quantidade = Input.nextInt();

                                    stockMorangos02 = stockMorangos02 + quantidade;
                                    System.out.println("Stock de morangos em loja = " + stockMorangos02 + " gramas.");
                                    break;
                                case 4:
                                    System.out.println("Introduza a quantidade de abacaxi em gramas");

                                    quantidade = Input.nextInt();

                                    stockAbacaxi02 = stockAbacaxi02 + quantidade;

                                    System.out.println("Stock de abacaxi em loja = " + stockAbacaxi02 + " gramas.");
                                    break;
                            }
                            break;
                        case 3:

                            System.out.println("Vender artigos\n1- Batatas\n2- Cenouras\n3- Morangos\n4- Abacaxi");
                            opcao = Input.nextInt();


                            switch (opcao) {
                                case 1:
                                    System.out.println("Introduza a quantidade de Batatas que quer vender em gramas");

                                    quantidade = Input.nextInt();

                                    if (quantidade <= stockBatatas02) {

                                        stockBatatas02 = stockBatatas02 - quantidade;
                                        System.out.println("Vendeu com sucesso " + quantidade + "gramas de Batatas\nStock em loja = " + stockBatatas02 + "gramas");
                                    }
                                    System.out.println("Quantidade indisponivel em Stock");
                                    break;

                                case 2:
                                    System.out.println("Introduza a quantidade de Cenouras que quer vender em gramas");

                                    quantidade = Input.nextInt();

                                    if (quantidade <= stockCenouras02) {

                                        stockCenouras02 = stockCenouras02 - quantidade;
                                        System.out.println("Vendeu com sucesso " + quantidade + "gramas de Batatas\nStock em loja = " + stockCenouras02 + "gramas");
                                    }
                                    System.out.println("Quantidade indisponivel em Stock");
                                    break;

                                case 3:
                                    System.out.println("Introduza a quantidade de Morangos que quer vender em gramas");

                                    quantidade = Input.nextInt();

                                    if (quantidade <= stockMorangos02) {

                                        stockMorangos02 = stockMorangos02 - quantidade;
                                        System.out.println("Vendeu com sucesso " + quantidade + "gramas de Batatas\nStock em loja = " + stockMorangos02 + "gramas");
                                    }
                                    System.out.println("Quantidade indisponivel em Stock");
                                    break;

                                case 4:
                                    System.out.println("Introduza a quantidade de Abacaxi que quer vender em gramas");

                                    quantidade = Input.nextInt();

                                    if (quantidade <= stockAbacaxi02) {

                                        stockAbacaxi02 = stockAbacaxi02 - quantidade;
                                        System.out.println("Vendeu com sucesso " + quantidade + "gramas de Batatas\nStock em loja = " + stockAbacaxi02 + "gramas");
                                    }
                                    System.out.println("Quantidade indisponivel em Stock");
                                    break;
                            }
                            break;


                        case 4:

                            System.out.println("transferir artigos para Loja 02\n1 - Batatas\n2 - Cenouras\n3 - Morangos\n4 - Abacaxi");
                            opcao = Input.nextInt();

                            switch (opcao) {
                                case 1:
                                    System.out.println("Introduza quantidade de Batatas que quer transferir");
                                    quantidade = Input.nextInt();

                                    if (quantidade <= stockBatatas02) {

                                        stockBatatas01 = stockBatatas01 + quantidade;
                                        stockBatatas02 = stockBatatas02 - quantidade;
                                    }
                                    System.out.println("Quantidade indisponivel em loja");
                                    break;

                                case 2:
                                    System.out.println("Introduza quantidade de Cenouras que quer transferir");
                                    quantidade = Input.nextInt();

                                    if (quantidade <= stockCenouras02) {

                                        stockCenouras01 = stockCenouras01 + quantidade;
                                        stockCenouras02 = stockCenouras02 - quantidade;
                                    }
                                    System.out.println("Quantidade indisponivel em loja");
                                    break;

                                case 3:
                                    System.out.println("Introduza quantidade de Morangos que quer transferir");
                                    quantidade = Input.nextInt();

                                    if (quantidade <= stockMorangos02) {

                                        stockMorangos01 = stockMorangos01 + quantidade;
                                        stockMorangos02 = stockMorangos02 - quantidade;
                                    }
                                    System.out.println("Quantidade indisponivel em loja");
                                    break;

                                case 4:
                                    System.out.println("Introduza quantidade de Abacaxi que quer transferir");
                                    quantidade = Input.nextInt();

                                    if (quantidade <= stockAbacaxi02) {

                                        stockAbacaxi01 = stockAbacaxi01 + quantidade;
                                        stockAbacaxi02 = stockAbacaxi02 - quantidade;
                                    }
                                    System.out.println("Quantidade indisponivel em loja");
                                    break;
                            }
                            break;

                        case 5:

                            System.out.println("Total de Loja 02 =" + total02 + "Euros");

                            break;
                        case 6:
                            System.out.println("Total das Lojas =" + total01 + total02 + "Euros");

                            break;
                        case 7:
                            System.out.println("Loja com mais valor");

                            if (total01<total02){

                                System.out.println("A loja com mais valor é a Loja02 com " + total02 + "Euros");

                            } else if (total01>total02) {

                                System.out.println("A loja com mais valor é a Loja01 com " + total01 + "Euros");

                            } else if (total01==total02) {
                                System.out.println("Ambas as lojas tem o mesmo valor de" + total02 + "Euros");

                            }

                            break;
                        case 8:
                            System.out.println("Programa encerrado");
                            contador = 1;
                            Input.nextLine();
                            break;
                        default:
                            System.out.println("Escolheu outro número");
                            break;
                    }
                }
            }
        }
        System.exit(0);





        while (!loginCorrecto){

            System.out.println("Menu de Login");
            System.out.println("Introduza o nome de usuário");

            utilizador = Input.nextLine();

            Input.next();

            if (utilizador.equals(user03)){

                loginCorrecto = true;
                System.out.println("Programa Encerrado\nObrigado");
                Input.next();

                System.exit(0);
            }

            System.out.println("Introduza a sua password");

            password = Input.next();

            Input.next();

            if (utilizador.equals(user03)) {

                loginCorrecto = true;
                System.out.println("Programa encerrado");


            } else if (utilizador.equals(user01) && password.equals(pass01)) {

                // Para isto temos de declarar novas variaveis, em que os stocks iniciam-se a zero.

                //Artigos: Batatas, Cenouras, Morangos, abacaxi.

                System.out.println("Login Correcto!\nBem-Vindo à Loja 01\nCódigo/Nome/Preço/Categoria/Stock");
                System.out.println("101/Batatas/0,69€ por kg/Alimentar/"+stockBatatas01+"g\n102/Cenouras/1,19€ por kg/Alimentar/"+stockCenouras01+"g\n103/Morangos/3,99€ por Kg/Alimentar/"+stockMorangos01+"g\n104/Abacaxi/4,99€ por Kg/Alimentar/"+stockAbacaxi01+"g");
                System.out.println("\nDigite a sua opção:\n1- Consultar Informações\n2- Adquirir\n3- Vender\n4- Transferir entre Lojas\n5- Calcular Total de Loja\n6- Calcular Total das Lojas\n7- Loja com mais valor\n8- Logout");



                opcao = Input.nextInt();
                switch (opcao) {
                    case 1:
                        System.out.println("Consulta de informações\nCodigo/Nome/Preço/Categoria/Stock\n");
                        System.out.println("101/Batatas/0,69€ por Kg/Alimentar/"+stockBatatas01+"g\n102/Cenouras/1,19€ por Kg/Alimentar/"+stockCenouras01+"g\n103/Morangos/3,99€ por Kg/Alimentar/"+stockMorangos01+"g\n104/Abacaxi/4,99€ por Kg/Alimentar/"+stockAbacaxi01+"g");
                        break;

                    case 2:

                        System.out.println("Adquirir artigos\n1- Batatas\n2- Cenouras\n3- Morangos\n4- Abacaxi");

                        opcao = Input.nextInt();

                        switch (opcao) {
                            case 1:
                                System.out.println("Introduza a quantidade de batatas em gramas");

                                quantidade = Input.nextInt();

                                stockBatatas01 = stockBatatas01 + quantidade;

                                System.out.println("Stock de batatas em loja = "+stockBatatas01+" gramas.");
                                break;
                            case 2:
                                System.out.println("Introduza a quantidade de cenouras em gramas");

                                quantidade = Input.nextInt();

                                stockCenouras01 = stockCenouras01 + quantidade;

                                System.out.println("Stock de cenouras em loja = "+stockCenouras01+" gramas.");
                                break;
                            case 3:
                                System.out.println("Introduza a quantidade de morangos em gramas");

                                quantidade = Input.nextInt();

                                stockMorangos01 = stockMorangos01 + quantidade;
                                System.out.println("Stock de morangos em loja = "+stockMorangos01+" gramas.");
                                break;
                            case 4:
                                System.out.println("Introduza a quantidade de abacaxi em gramas");

                                quantidade = Input.nextInt();

                                stockAbacaxi01 = stockAbacaxi01 + quantidade;

                                System.out.println("Stock de abacaxi em loja = "+stockAbacaxi01+" gramas.");
                                break;
                            default:
                                System.out.println("Escolheu outro número");
                                break;
                        }
                    case 3:
                        System.out.println("Vender artigos");
                        break;
                    case 4:
                        System.out.println("transferir artigos");
                        break;
                    case 5:
                        System.out.println("Total de Loja");
                        break;
                    case 6:
                        System.out.println("Total das Lojas");
                        break;
                    case 7:
                        System.out.println("Loja com mais valor");
                        break;
                    case 8:
                        System.out.println("Programa encerrado");
                        break;
                    default:
                        System.out.println("Escolheu outro número");
                        break;
                }

            }else if (utilizador.equals(user02) && password.equals(pass02)) {

                System.out.println("Bem-Vindo à loja 02\nDigite a sua opção:\n1- Consultar Informações\n2- Adquirir\n3- Vender\n4- Transferir entre Lojas\n5- Calcular Total de Loja\n6- Calcular Total das Lojas\n7- Loja com mais valor\n8- Logout");

                opcao = Input.nextInt();
                switch (opcao) {
                    case 1:
                        System.out.println("Consulta de informações");
                        break;
                    case 2:
                        System.out.println("Adquirir artigos");
                        break;
                    case 3:
                        System.out.println("Vender artigos");
                        break;
                    case 4:
                        System.out.println("transferir artigos");
                        break;
                    case 5:
                        System.out.println("Total de Loja");
                        break;
                    case 6:
                        System.out.println("Total das Lojas");
                        break;
                    case 7:
                        System.out.println("Loja com mais valor");
                        break;
                    case 8:
                        System.out.println("Programa encerrado");
                        break;
                }

            }
        }
    }
}
