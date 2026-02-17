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

    public Reserva(int numeroDias, String quarto){

    }

    public Reserva(){
        nomeReserva = new String[10];
        quartoReserva = new String[10];
        diasReserva = new int[10];
        valorReserva = new Double[10];

    }

    // Validação Dias
    public void setnumeroDias(int dias) {
        this.numeroDias = dias;
    }

    public void getValidaDias() throws Exception{
        this.numeroDias = validaDias(numeroDias);
    }

    private int validaDias(int dias) throws Exception{
        if(dias < 1){
            throw new Exception("Numero de dias Invalido!!! Coloque Novamente");
        }
        return numeroDias;
    }



    //Validação valor Diaria
    public void setValorDiaria(Double valorReserva) {
        this.valorDiaria = valorReserva;
    }

    private Double validaValorDiaria(Double valorReserva) throws Exception{
        if(valorReserva <= 0){
            throw new Exception("Valor da diaria invalido!!! Coloque Novamente");
        }
        return valorDiaria;
    }

    public void getValidaValor() throws Exception{
        this.valorDiaria = validaValorDiaria(valorDiaria);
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