package construtores.entity;

import java.util.Arrays;

public class Reserva {
    private String nome;
    private String quarto;
    private int numeroDias;
    private Double valorDiaria;
    private String[] nomeReserva;
    private String[] quartoReserva;
    private int[] diasReserva;
    private Double[] valorReserva;
    private static int contadorLista;
    private static int contadorQuarto;
    private static int contadorDias;
    private static int contadorValor;

    public Reserva(String nome, String quarto){

    }

    public Reserva(){
        nomeReserva = new String[10];
        quartoReserva = new String[10];
        diasReserva = new int[10];
        valorReserva = new Double[10];
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getQuarto() {
        return quarto;
    }

    //Nome
    public String[] getnomeReserva() {
        return nomeReserva;
    }

    public void adicionarLista(String nome) {
        nomeReserva[contadorLista] = nome;
        contadorLista++;
    }

    //Quarto
    public String[] getQuartoReserva() {
        return quartoReserva;
    }

    public void adicionarQuarto(String quarto){
        quartoReserva[contadorQuarto] = quarto;
        contadorQuarto++;
    }

    //Numero de dias
    public int[] getDiasReserva() {
        return diasReserva;
    }

    public void adicionarDias(int dias){
        diasReserva[contadorDias] = dias;
        contadorDias++;
    }

    //Valor
    public Double[] getValorReserva() {
        return valorReserva;
    }

    public void adicionarValor(Double valor){
        valorReserva[contadorValor] = valor;
        contadorValor++;
    }
}