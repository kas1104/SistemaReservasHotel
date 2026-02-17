package metodos.entity;
import construtores.entity.Reserva;

//Conexões para as classes entidades que serão utilizadas

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Objects;

//Biblioteca Scanner para receber os dados digitados pelo usuario
import java.util.Scanner;

//Classe entidade que possui os metodos para execução das funções do sistema
public class Menus {

    //Função Menu que exibe um menu com varias opções ao usuario
    //Função recebe os objetos instanciados da classe principal como parametros para evitar de instacia-los novamente a cada função
    //Função possui a clausula throws Exception para exibir a mensagens de erro pelas exceções do sitema
    public static void menuPrincipal(Reserva reservaCliente, Scanner sc) throws Exception{
        //Titulo do sistema
        System.out.println("################# MENU PRINCIPAL #################");

        //Quebra de linha
        System.out.println();

        //Parametro que pergunta ao usuario qual função ele quer realizar
        System.out.println("1-- Cadastrar reserva\n2--Lista de Reservas\n3--Buscar Hospede\n4--Lista de forma decrescente\n5--Sair");
        System.out.print("Digite uma opção: ");
        int numDecide = sc.nextInt();

        //Estrutura condicional switch que verifica qual das opções o usuario escolheu para puxar o metodo da determinada opção definida do sistema
        switch(numDecide){
            case 1:
                //Metodo que possui a função de cadastrar um cliente e que recebe os objetos instanciados das demais classes e bibliotecas
                cadastrarReserva(reservaCliente, sc);
                break;

            case 2:
                //Metodo que possui a função de exibir os clientes cadastrados pelo usuario e que recebe os objetos instanciados das demais classes e bibliotecas
                listarReservas(reservaCliente, sc);
                //Metodo que retorna a função Menu para que após a exibição da lista ele ja retorne ao menu
                menuPrincipal(reservaCliente, sc);
                break;

            case 3:
                //Metodo que possui a função de buscar um determinado cliente e que recebe os objetos instanciados das demais classes e bibliotecas
                buscarReserva(reservaCliente, sc);
                //Metodo que retorna a função Menu para que após a exibição da lista ele ja retorne ao menu
                menuPrincipal(reservaCliente, sc);
                break;

            case 4:
                //Metodo que possui a função de listar os clientes de forma decrescente pelo numero de dias reservados e que recebe os objetos instanciados das demais classes e bibliotecas
                decrescenteReservas(reservaCliente, sc);
                //Metodo que retorna a função Menu para que após a exibição da lista ele ja retorne ao menu
                menuPrincipal(reservaCliente, sc);
                break;

                //Opção de Sair que apenas encerra o sistema quando o usuario determinar
            case 5:
                return;

                //case default que se receber qualquer outro valor que não seja umas das 5 opções ele retorna ao menu novamente
            default:
                System.out.println("Escreva um valor valido");
                menuPrincipal(reservaCliente, sc);
                break;
        }
    }

    public static void cadastrarReserva(Reserva reservaCliente, Scanner sc) throws Exception{

        for (int x = 0; x < reservaCliente.getnomeReserva().length; x++) {

            if (reservaCliente.getnomeReserva()[reservaCliente.getnomeReserva().length - 1] != null) {
                System.out.println("\nReservas já preenchidas!!!\n");
                menuPrincipal(reservaCliente, sc);
            }
            else
            {
                System.out.println("\nQuer escrever um nome? 1--Sim ou 2--não");
                int decidir = sc.nextInt();

                int media = 1;

                if (decidir == 1) {

                    sc.nextLine();
                    for (int y = 0; y < media; y++) {

                        //Nome Reserva
                        System.out.println("\nDigite seu nome: ");
                        String nome = sc.nextLine();

                        reservaCliente.adicionarLista(nome);

                        //Quarto reserva
                        System.out.println("\nDigite o Quarto que o hospede deseja: as opções são Standard, Luxo e Presidencial");
                        String quarto = sc.nextLine();

                        reservaCliente.adicionarQuarto(quarto);

                        //Dias reserva
                        System.out.println("\nDigite o quantos dias o hospede reservara: ");
                        int dias = sc.nextInt();

                        reservaCliente.setnumeroDias(dias);

                        reservaCliente.getValidaDias();

                        reservaCliente.adicionarDias(dias);

                        //Valor
                        System.out.println("\n Digite o valor da diaria: ");
                        Double diaria = sc.nextDouble();

                        diaria = diaria * dias;

                        reservaCliente.setValorDiaria(diaria);

                        reservaCliente.getValidaValor();

                        reservaCliente.adicionarValor(diaria);

                    }
                    media = media + 1;

                } else {
                    menuPrincipal(reservaCliente, sc);
                    break;
                }
            }

        }
        System.out.println("\nTodas as reservas ja foram\n");
        menuPrincipal(reservaCliente, sc);
    }

    public static void listarReservas(Reserva reservaCliente, Scanner sc) throws Exception{
        for(int x = 0; x < reservaCliente.getnomeReserva().length; x++){
            if(reservaCliente.getnomeReserva()[x] != null ){
                System.out.println("\nO nome do cliente é: " + reservaCliente.getnomeReserva()[x] + ", O quarto do cliente é: " + reservaCliente.getQuartoReserva()[x] + ", A quantidade de dias que o cliente reservou é: " + reservaCliente.getDiasReserva()[x] + ", O valor da reserva é: " + reservaCliente.getValorReserva()[x]);
            }
        }
        System.out.println();
        menuPrincipal(reservaCliente, sc);
    }

    public static void buscarReserva(Reserva reservaCliente, Scanner sc) throws Exception{

        sc.nextLine();
        System.out.println("\nDigite o nome que quer buscar? ");
        String nomeBuscar = sc.nextLine();


            //Estrutura de repetição verifica todos os valores da lista e retorna apenas o valor desejado pelo usuario
            for (int x = 0; x < reservaCliente.getnomeReserva().length; x++) {

                //Condição que transforma os valores dentro da lista nomeReserva em minuscula e pergunta se contem o nome digitado pelo usuario que o transforma em minusculo para fazer o filtro da busca
                if (reservaCliente.getnomeReserva()[x].toLowerCase().contains(nomeBuscar.toLowerCase())) {
                    System.out.println("\nNome achado: " + reservaCliente.getnomeReserva()[x] + ", o tipo de quarto do hospede: " + reservaCliente.getQuartoReserva()[x] + ", A quantidade de dias que o cliente reservou é: " + reservaCliente.getDiasReserva()[x] + ", O valor da reserva é: " + reservaCliente.getValorReserva()[x]);
                    break;
                }
                //Estrutura condicional que tem a função de exibir uma mensagem se a utlima posição da lista não tiver sido preenchida
                if(reservaCliente.getnomeReserva()[x] == null && x == 9) {
                    System.out.println("\nNenhuma reserva com esse nome! \n");
                }
            }

        System.out.println();
        menuPrincipal(reservaCliente, sc);
    }

    public static void decrescenteReservas(Reserva reservaCliente, Scanner sc) throws Exception{
        System.out.println();
        for(int x = 0; x < reservaCliente.getnomeReserva().length; x++){
                for(int y = x; y < reservaCliente.getnomeReserva().length; y++) {

                    if(reservaCliente.getDiasReserva()[x] < reservaCliente.getDiasReserva()[y]){
                        //Nome
                        String decrescenteNome = reservaCliente.getnomeReserva()[x];
                        reservaCliente.getnomeReserva()[x] = reservaCliente.getnomeReserva()[y];
                        reservaCliente.getnomeReserva()[y] = decrescenteNome;

                        //Quarto
                        String decrescenteQuarto = reservaCliente.getQuartoReserva()[x];
                        reservaCliente.getQuartoReserva()[x] = reservaCliente.getQuartoReserva()[y];
                        reservaCliente.getQuartoReserva()[y] = decrescenteQuarto;

                        //Dias
                        int decrescenteDias = reservaCliente.getDiasReserva()[x];
                        reservaCliente.getDiasReserva()[x] = reservaCliente.getDiasReserva()[y];
                        reservaCliente.getDiasReserva()[y] = decrescenteDias;

                        //Valor
                        Double decrescenteValor = reservaCliente.getValorReserva()[x];
                        reservaCliente.getValorReserva()[x] = reservaCliente.getValorReserva()[y];
                        reservaCliente.getValorReserva()[y] = decrescenteValor;
                    }

                }
                if(reservaCliente.getnomeReserva()[x] != null) {
                    System.out.println("\nOs nome são: " + reservaCliente.getnomeReserva()[x] + ", o tipo de quarto do hospede: " + reservaCliente.getQuartoReserva()[x] + ", A quantidade de dias que o cliente reservou é: " + reservaCliente.getDiasReserva()[x] + ", O valor da reserva é: " + reservaCliente.getValorReserva()[x]);
                }
        }
        System.out.println();
        menuPrincipal(reservaCliente, sc);
    }
}
