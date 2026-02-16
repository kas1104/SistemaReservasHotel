package construtores.entity;

import java.util.Arrays;

public class Reserva {
    private String nome;
    private String quarto;
    private int numeroDias;
    private Double valorDiaria;
    private String[] nomeReserva;
    private static int contadorLista;


   /* public Reserva(String nome, String quarto){
        this.nome = nome;

    }*/

    public Reserva(){
        nomeReserva = new String[10];
    }

    public String getNome() {
        return nome;
    }

    public String getQuarto() {
        return quarto;
    }

    public String[] getnomeReserva() {
        return nomeReserva;
    }

    //Nome
    public void adicionarLista(String nome) {
        nomeReserva[contadorLista] = nome;
        contadorLista++;
    }

    //Quarto
    public void adicionarQuarto(String quarto) {
        nomeReserva[contadorLista] = quarto;
        contadorLista++;
    }

    @Override
    public String toString() {
        String s = nome;
        return s;
    }
}
