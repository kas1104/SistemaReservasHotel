package metodos.entity;
import construtores.entity.Reserva;

import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;


public class Menus {

    public static void menuPrincipal(Reserva reservaCliente, Scanner sc){
        System.out.println("################# MENU PRINCIPAL #################");

        System.out.println();

        System.out.println("1-- Cadastrar reserva\n2--Lista de Reservas\n3--Buscar HospedeN\n4--Lista de forma decrescente\n5--Sair");
        System.out.print("Digite uma opção: ");
        int numDecide = sc.nextInt();

        switch(numDecide){
            case 1:
                cadastrarReserva(reservaCliente, sc);
                break;

            case 2:
                listarReservas(reservaCliente, sc);
                break;

            case 3:
                buscarReserva(reservaCliente, sc);
                break;

            case 4:
                decrescenteReservas(reservaCliente, sc);
                break;

            case 5:
                break;

            default:
                System.out.println("Escreva um valor valido");
                menuPrincipal(reservaCliente, sc);
                break;
        }
    }

    public static void cadastrarReserva(Reserva reservaCliente, Scanner sc){

            for (int x = 0; x < reservaCliente.getnomeReserva().length; x++) {

                if (reservaCliente.getnomeReserva()[x] != null && reservaCliente.getnomeReserva().length <= 10) {
                    System.out.println("\nReservas já preenchidas\n");
                    menuPrincipal(reservaCliente, sc);
                }
                else
                {
                    System.out.println("Quer escrever um nome? 1--Sim ou 2--não");
                    int decidir = sc.nextInt();

                    int media = 1;

                    if (decidir == 1) {
                        sc.nextLine();
                        for (int y = 0; y < media; y++) {
                            System.out.println("Digite seu nome: ");
                            String nome = sc.nextLine();

                            reservaCliente.adicionarLista(nome);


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
            if(reservaCliente.getnomeReserva()[x] != null){
                System.out.println("Os nome são: " + reservaCliente.getnomeReserva()[x]);
            }
        }
        System.out.println();
        menuPrincipal(reservaCliente, sc);
    }

    public static void buscarReserva(Reserva reservaCliente, Scanner sc){

        sc.nextLine();
        for(int x = 0; x < reservaCliente.getnomeReserva().length; x++){

            System.out.println("Qual nome você quer buscar? ");
            String nomeBuscar = sc.nextLine();

            for(String nome : reservaCliente.getnomeReserva()) {

                if(Objects.equals(nome, nomeBuscar)) {
                    System.out.println("Os nome são: " + nome);
                }
                else{
                    System.out.println("Hospede não encontrado!");
                }
            }
        }
    }

    public static void decrescenteReservas(Reserva reservaCliente, Scanner sc){
        System.out.println();
        for(int x = 0; x < reservaCliente.getnomeReserva().length; x++){
                for(int y = x; y < reservaCliente.getnomeReserva().length; y++) {

                    String decrescente = reservaCliente.getnomeReserva()[x];
                    reservaCliente.getnomeReserva()[x] = reservaCliente.getnomeReserva()[y];
                    reservaCliente.getnomeReserva()[y] = decrescente;

                }
                if(reservaCliente.getnomeReserva()[x] != null) {
                    System.out.println("Os nome são: " + reservaCliente.getnomeReserva()[x]);
                }
        }
        System.out.println();
        menuPrincipal(reservaCliente, sc);
    }

}
