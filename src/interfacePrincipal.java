//Conexões com as demais classes entidades para exibição dos processos do sistema
import construtores.entity.Reserva;
import metodos.entity.Menus;

//Biblioteca util que recebe a classe Scanner
import java.util.Scanner;

public class interfacePrincipal {

    //Função principal que recebe os demais metodos e funções de cada classe entidade
    //Função possui a clausula throws Exception para exibir a mensagens de erro pelas exceções do sitema
    public static void main(String[] args) throws Exception{

        //Objetos instanciados na função principal
        Scanner sc = new Scanner(System.in);
        Reserva reservaCliente = new Reserva();
        Menus interfacePrincipal = new Menus();

        //Objeto estatico instaciado que recebe a função menu principal e que passa com parametro os objetos instaciados das demais classes
        //Impede bugs de limpeza de memoria e de repetir instanciações nos demais metodos das classes entidade
        Menus.menuPrincipal(reservaCliente, sc);

        //Parametro que impede o vazamento de memoria pelo scanner
        sc.close();
    }
}
