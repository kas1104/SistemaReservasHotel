package construtores.entity;

import java.util.Arrays;

public class Reserva {

    //Atributos da classe entidade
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

    //Construtor que recebe o numero de dias e o quarto do usuario
    public Reserva(int numeroDias, String quarto){

    }

    //Construtor que faz a instaciação das listas e define o tamanho delas
    public Reserva(){
        nomeReserva = new String[10];
        quartoReserva = new String[10];
        diasReserva = new int[10];
        valorReserva = new Double[10];

    }

    // Validação Dias
    //Metodo que recebe o numero de dias do usuario e o atribui ao atributo da classe entidade correspondente
    public void setnumeroDias(int dias) {
        this.numeroDias = dias;
    }

    //Metodo que retorna a função validaDias
    public void getValidaDias() throws Exception{
        this.numeroDias = validaDias(numeroDias);
    }

    //Função validaDias que faz a verificação do numero de dias definido pelo usuario e se ele atende aos requisitos definidos pelo sistema
    private int validaDias(int dias) throws Exception{

        //Estrutura condicional que verifica se o numero de dias definido pelo usuario é menor que 1, e se for ele exibe uma mensagem de erro e encerra o sistema
        if(dias < 1){
            throw new Exception("Numero de dias Invalido!!! Coloque Novamente");
        }

        //Se o numero de dias definido pelo usuario estiver dentro dos parametro então ele retorna o numero de dias sem qualquer advertencia
        return numeroDias;
    }

    //Validação valor Diaria
    //Metodo que recebe o valor da diaria e o atribui ao atributo da classe entidade correspondente
    public void setValorDiaria(Double valorReserva) {
        this.valorDiaria = valorReserva;
    }

    //Função validaValorDiaria que faz a verificação do valor da total da diaria definido pelo usuario e se ele atende aos requisitos definidos pelo sistema
    private Double validaValorDiaria(Double valorReserva) throws Exception{

        //Estrutura condicional que verifica se o valor da reserva definido pelo usuario e se ele é menor ou igual a 0, e se for ele exibe uma mensagem de erro e encerra o sistema
        if(valorReserva <= 0){
            throw new Exception("Valor da diaria invalido!!! Coloque Novamente");
        }
        //Se o valor da diaria definido pelo usuario estiver dentro dos parametro então ele retorna o valor sem qualquer advertencia
        return valorDiaria;
    }

    //Metodo que retorna a função validaDias
    public void getValidaValor() throws Exception{
        this.valorDiaria = validaValorDiaria(valorDiaria);
    }

    //Nome
    //Metodo que retorna todos os valores dentra da lista nomeReserva
    public String[] getnomeReserva() {
        return nomeReserva;
    }

    //metodo que atribui cada nome digitado pelo usuario a lista nomeReserva
    public void adicionarLista(String nome) {
        nomeReserva[contadorLista] = nome;
        contadorLista++;
    }

    //Quarto
    //Metodo que retorna todos os valores dentra da lista QuartoReserva
    public String[] getQuartoReserva() {
        return quartoReserva;
    }

    //metodo que atribui cada quarto digitado pelo usuario a lista QuartoReserva
    public void adicionarQuarto(String quarto){
        quartoReserva[contadorQuarto] = quarto;
        contadorQuarto++;
    }

    //Numero de dias
    //Metodo que retorna todos os valores dentra da lista DiasReserva
    public int[] getDiasReserva() {
        return diasReserva;
    }

    //metodo que atribui cada quantidade dias reservado pelo usuario a lista diasReserva
    public void adicionarDias(int dias){
        diasReserva[contadorDias] = dias;
        contadorDias++;
    }

    //Valor
    //Metodo que retorna todos os valores dentra da lista ValorReserva
    public Double[] getValorReserva() {
        return valorReserva;
    }

    //metodo que atribui cada valor Total das reservas pelo usuario a lista valorReserva
    public void adicionarValor(Double valor){
        valorReserva[contadorValor] = valor;
        contadorValor++;
    }
}