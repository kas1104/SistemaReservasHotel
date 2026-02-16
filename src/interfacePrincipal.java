import construtores.entity.Reserva;
import metodos.entity.Menus;

import java.util.Scanner;

public class interfacePrincipal {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Reserva reservaCliente = new Reserva();
        Menus interfacePrincipal = new Menus();


        Menus.menuPrincipal(reservaCliente, sc);




    }
}
