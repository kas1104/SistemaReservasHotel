package metodos.entity;
import construtores.entity.Reserva;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;


public class Menus {

    public static void menuPrincipal(Reserva reservaCliente, Scanner sc){
        System.out.println("################# MENU PRINCIPAL #################");

        System.out.println();

        System.out.println("1-- Cadastrar reserva\n2--Lista de Reservas\n3--Buscar Hospede\n4--Lista de forma decrescente\n5--Sair");
        System.out.print("Digite uma opção: ");
        int numDecide = sc.nextInt();

        switch(numDecide){
            case 1:
                cadastrarReserva(reservaCliente, sc);
                break;

            case 2:
                listarReservas(reservaCliente, sc);
                menuPrincipal(reservaCliente, sc);
                break;

            case 3:
                buscarReserva(reservaCliente, sc);
                menuPrincipal(reservaCliente, sc);
                break;

            case 4:
                decrescenteReservas(reservaCliente, sc);
                menuPrincipal(reservaCliente, sc);
                break;

            case 5:
                return;


            default:
                System.out.println("Escreva um valor valido");
                menuPrincipal(reservaCliente, sc);
                break;
        }
    }

    public static void cadastrarReserva(Reserva reservaCliente, Scanner sc){

        for (int x = 0; x < reservaCliente.getnomeReserva().length; x++) {

            if (reservaCliente.getnomeReserva()[reservaCliente.getnomeReserva().length - 1] != null) {
                System.out.println("\nReservas já preenchidas\n");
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
                        System.out.println("\nDigite o Quarto que o hospede deseja: ");
                        String quarto = sc.nextLine();

                        reservaCliente.adicionarQuarto(quarto);

                        //Dias reserva
                        System.out.println("\nDigite o quantos dias o hospede reservara: ");
                        int dias = sc.nextInt();

                        reservaCliente.adicionarDias(dias);

                        //Valor
                        System.out.println("\n Digite o valor da diaria: ");
                        Double diaria = sc.nextDouble();

                        diaria = diaria * dias;

                        reservaCliente.adicionarValor(diaria);

                    }
                    media = media + 1;

                } else {
                    menuPrincipal(reservaCliente, sc);
                    break;
                }
            }

        }
        System.out.println("Todas as reservas ja foram");
        menuPrincipal(reservaCliente, sc);
    }

    public static void listarReservas(Reserva reservaCliente, Scanner sc){
        for(int x = 0; x < reservaCliente.getnomeReserva().length; x++){
            if(reservaCliente.getnomeReserva()[x] != null ){
                System.out.println("O nome do cliente é: " + reservaCliente.getnomeReserva()[x] + ", O quarto do cliente é: " + reservaCliente.getQuartoReserva()[x] + ", A quantidade de dias que o cliente reservou é: " + reservaCliente.getDiasReserva()[x] + ", O valor da reserva é: " + reservaCliente.getValorReserva()[x]);
            }
        }
        System.out.println();
        menuPrincipal(reservaCliente, sc);
    }

    public static void buscarReserva(Reserva reservaCliente, Scanner sc) {

        sc.nextLine();
        System.out.println("Digite o nome que quer buscar? ");
        String nomeBuscar = sc.nextLine();


            //Estrutura de repetição verifica todos os valores da lista e retorna apenas o valor desejado pelo usuario
            for (int x = 0; x < reservaCliente.getnomeReserva().length; x++) {

                //Condição que transforma os valores dentro da lista nomeReserva em minuscula e pergunta se contem o nome digitado pelo usuario que o transforma em minusculo para fazer o filtro da busca
                if (reservaCliente.getnomeReserva()[x].toLowerCase().contains(nomeBuscar.toLowerCase())) {
                    System.out.println("Nome achado: " + reservaCliente.getnomeReserva()[x] + ", o tipo de quarto do hospede: " + reservaCliente.getQuartoReserva()[x] + ", A quantidade de dias que o cliente reservou é: " + reservaCliente.getDiasReserva()[x] + ", O valor da reserva é: " + reservaCliente.getValorReserva()[x]);
                    break;
                }
                //Estrutura condicional que tem a função de exibir uma mensagem se a utlima posição da lista não tiver sido preenchida
                if(reservaCliente.getnomeReserva()[x] == null && x == 9) {
                    System.out.println("Nenhuma reserva com esse nome! ");
                }
            }

        System.out.println();
        menuPrincipal(reservaCliente, sc);
    }

    public static void decrescenteReservas(Reserva reservaCliente, Scanner sc){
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
                    System.out.println("Os nome são: " + reservaCliente.getnomeReserva()[x] + ", o tipo de quarto do hospede: " + reservaCliente.getQuartoReserva()[x] + ", A quantidade de dias que o cliente reservou é: " + reservaCliente.getDiasReserva()[x] + ", O valor da reserva é: " + reservaCliente.getValorReserva()[x]);
                }
        }
        System.out.println();
        menuPrincipal(reservaCliente, sc);
    }

}
