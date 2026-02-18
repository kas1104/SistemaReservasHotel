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
                System.exit(0);
                break;

                //case default que se receber qualquer outro valor que não seja umas das 5 opções ele retorna ao menu novamente
            default:
                System.out.println("Escreva um valor valido");
                menuPrincipal(reservaCliente, sc);
                break;
        }
    }

    //Função que faz o cadastro de reservas
    //Função recebe os objetos instanciados da classe principal como parametros para evitar de instacia-los novamente a cada função
    //Função possui a clausula throws Exception para exibir a mensagens de erro pelas exceções do sitema
    public static void cadastrarReserva(Reserva reservaCliente, Scanner sc) throws Exception{

        //Estrutura de repetição que executa os parametros dentro dele enquanto a variavel x for menor que o tamanho defindo no sistema
        for (int x = 0; x < reservaCliente.getnomeReserva().length; x++) {

            //Estrutura de condição que verifica se todas as posições da lista estão preenchidas
            //Verificando se a ultima posição esta preenchida
            if (reservaCliente.getnomeReserva()[reservaCliente.getnomeReserva().length - 1] != null) {

                //mostra a mensagem que todas as vagas estão preenchidas e retorna ao menu
                System.out.println("\nReservas já preenchidas!!!\n");
                menuPrincipal(reservaCliente, sc);
            }
            //Senão ele pergunta ao usuario se deseja cadastrar a reserva de um cliente
            else
            {
                //Mensagem que pergunta ao usuario se ele quer cadastrar uma reserva
                System.out.println("\nDeseja cadastrar uma Reserva? 1--Sim ou 2--não");

                //Variavel inteira que recebe a resposta do usuario
                int decidir = sc.nextInt();

                //Variavel que serve como um limite para pergunta ao usuario se ele deseja cadastrar uma nova reserva ao final de cada cadastro
                int media = 1;

                //Estrutura condicional que receber o valor digitado pelo usuario
                //Se ele colocar Sim, ele será levado ao perguntas de cadastro do usuario
                if (decidir == 1) {

                    //Parametro para limpar o buffer da memoria para receber os proximos valores
                    sc.nextLine();

                    //Estrutura de repetição que exibe as mensagens de cadastro de reserva
                    for (int y = 0; y < media; y++) {

                        //Nome Reserva
                        //Parametro que pergunta ao usuario qual o nome do Cliente
                        System.out.println("\nDigite o Nome do Cliente: ");
                        String nome = sc.nextLine();

                        //Objeto instaciado que chama o metodo de adicionar um nome a lista nome definida na classe entidade
                        reservaCliente.adicionarLista(nome);

                        //Quarto reserva
                        //Parametro que pergunta ao usuario qual o quarto que o cliente deseja
                        System.out.println("\nDigite o Quarto que o hospede deseja: as opções são Standard, Luxo e Presidencial");
                        String quarto = sc.nextLine();

                        //Objeto instaciado que chama o metodo de adicionar o quarto desejado a lista quartoReserva definida na classe entidade
                        reservaCliente.adicionarQuarto(quarto);

                        //Dias reserva
                        //Parametro que pergunta ao usuario qual o quarto que o cliente deseja
                        System.out.println("\nDigite o quantos dias o hospede irá reserva: ");
                        int dias = sc.nextInt();

                        //Objeto instaciado que define o quantidade de dias que o usuario digitou e guarda no atributo dias
                        reservaCliente.setnumeroDias(dias);

                        //Objeto instaciado que chama o metodo de validaçãoDias e verifica se a quantidade de dias está de acordo com as regras definidas pelo sistema
                        reservaCliente.getValidaDias();

                        //Objeto instaciado que chama o metodo de adicionar quantos dias o cliente reservou a lista diasReserva definida na classe entidade
                        reservaCliente.adicionarDias(dias);

                        //Valor
                        //Parametro que pergunta ao usuario qual o valor da diaria de acordo com o quarto que o cliente escolheu
                        System.out.println("\n Digite o valor da diaria: ");
                        Double diaria = sc.nextDouble();

                        //Calculo que recebe o valor da diaria definida pelo usuario e multiplica pela quantidade de dias que o cliente reservou
                        diaria = diaria * dias;

                        //Objeto instaciado que define o valor da diaria e guarda no atributo Valor
                        reservaCliente.setValorDiaria(diaria);

                        //Objeto instaciado que chama o metodo de validaçãoValor e verifica se o resultado do calculo da diaria está de acordo com as regras definidas pelo sistema
                        reservaCliente.getValidaValor();

                        //Objeto instaciado que chama o metodo de adicionar os valores de cada reserva na lista valorReserva definida na classe entidade
                        reservaCliente.adicionarValor(diaria);

                    }
                    //Parametro que soma mais 1 ao variavel media para que o sistema pergunte apenas uma vez se o usurio quer cadastrar um usurio
                    media = media + 1;

                    //Se o usuario não quiser cadastrar um cliente e sua reserva ele voltará ao menu
                } else {
                    menuPrincipal(reservaCliente, sc);
                    //Comando para parar e ficar no menu e impedir do sistema executar linhas de codigo que não foram chamadas
                    break;
                }
            }

        }
        //Parametro que mostra que se todas as posições das listas foram preenchidas então ele exibira a mensagem de que Todas as reservas ja foram definas e retornara ao menu principal
        System.out.println("\nTodas as reservas ja foram definas\n");
        menuPrincipal(reservaCliente, sc);
    }

    //Função que exibe a lista de reservas dos clientes, cadastradas pelo usuario
    //Função recebe os objetos instanciados da classe principal como parametros para evitar de instacia-los novamente a cada função
    //Função possui a clausula throws Exception para exibir a mensagens de erro pelas exceções do sitema
    public static void listarReservas(Reserva reservaCliente, Scanner sc) throws Exception{

        //Estrutura de repetição que recebe os valores definidos na lista e que possui como tamanho a lista nomeReserva, o que não irá interferir em nada as demais listas pois são todas do mesmo tamanho
        for(int x = 0; x < reservaCliente.getnomeReserva().length; x++){

            //Estrutura condicional que verifica apenas as posições que não são nulas e exibe-as para evitar repetir valores nulos e contribuindo para organização visual do usuario
            if(reservaCliente.getnomeReserva()[x] != null ){
                //mensagem que exibe as informações cadastradas pelo usuario de acordo com suas posições
                System.out.println("\nO nome do cliente é: " + reservaCliente.getnomeReserva()[x] + ", O quarto do cliente é: " + reservaCliente.getQuartoReserva()[x] + ", A quantidade de dias que o cliente reservou é: " + reservaCliente.getDiasReserva()[x] + ", O valor da reserva é: " + reservaCliente.getValorReserva()[x] + "\n");
            }
        }
        //Parametro que é executado após a exibição da lista que retorna ao menu principal
        System.out.println();
        menuPrincipal(reservaCliente, sc);
    }

    //Função que realiza a busca por um nome de cliente especifico
    //Função recebe os objetos instanciados da classe principal como parametros para evitar de instacia-los novamente a cada função
    //Função possui a clausula throws Exception para exibir a mensagens de erro pelas exceções do sitema
    public static void buscarReserva(Reserva reservaCliente, Scanner sc) throws Exception{

        //Parametro para limpar o buffer da memoria para receber os proximos valores
        sc.nextLine();

        //mensagem que pergunta ao usuario qual nome de cliente ele quer buscar
        System.out.println("\nDigite o nome que quer buscar? ");
        String nomeBuscar = sc.nextLine();


            //Estrutura de repetição verifica todos os valores da lista e retorna apenas o valor desejado pelo usuario
            for (int x = 0; x < reservaCliente.getnomeReserva().length; x++) {

                //Condição que transforma os valores dentro da lista nomeReserva em minuscula e pergunta se contem o nome digitado pelo usuario que o transforma em minusculo para fazer o filtro da busca
                if (reservaCliente.getnomeReserva()[x].toLowerCase().contains(nomeBuscar.toLowerCase())) {

                    //Exibe os dados do cliente que foi feito a busca
                    System.out.println("\nNome achado: " + reservaCliente.getnomeReserva()[x] + ", o tipo de quarto do hospede: " + reservaCliente.getQuartoReserva()[x] + ", A quantidade de dias que o cliente reservou é: " + reservaCliente.getDiasReserva()[x] + ", O valor da reserva é: " + reservaCliente.getValorReserva()[x] + "\n");
                    break;
                }
                //Estrutura condicional que tem a função de exibir uma mensagem se a utlima posição da lista não tiver sido preenchida
                if(reservaCliente.getnomeReserva()[x] == null && x == 9) {
                    System.out.println("\nNenhuma reserva com esse nome! \n");
                }
            }

        //Parametro que retorna ao menu Principal após realizar as funções definidas
        System.out.println();
        menuPrincipal(reservaCliente, sc);
    }

    //Função que exibe a lista completa de todos os clientes cadastrados de forma decrescente pelo numero de dias reservados
    //Função recebe os objetos instanciados da classe principal como parametros para evitar de instacia-los novamente a cada função
    //Função possui a clausula throws Exception para exibir a mensagens de erro pelas exceções do sitema
    public static void decrescenteReservas(Reserva reservaCliente, Scanner sc) throws Exception{

        //Parametro para limpar o buffer da memoria para receber os proximos valores
        System.out.println();

        //Estrutura de repetição que realiza a inversão dos valores
        for(int x = 0; x < reservaCliente.getnomeReserva().length; x++){

            //Estrutura de repetição que verifica os valores de cada posição e executa os parametros de troca definidos pelo sistema
                for(int y = x; y < reservaCliente.getnomeReserva().length; y++) {

                    //Estrutura condicional que verifica se o numero de dias da posição x é menor que o numero de dias da posição y
                    if(reservaCliente.getDiasReserva()[x] < reservaCliente.getDiasReserva()[y]){

                        //Nome
                        //Metodo bubble sort que realiza a troca das posições de cada um dos nomes
                        String decrescenteNome = reservaCliente.getnomeReserva()[x];
                        reservaCliente.getnomeReserva()[x] = reservaCliente.getnomeReserva()[y];
                        reservaCliente.getnomeReserva()[y] = decrescenteNome;

                        //Quarto
                        //Metodo bubble sort que realiza a troca das posições de cada um dos quartos
                        String decrescenteQuarto = reservaCliente.getQuartoReserva()[x];
                        reservaCliente.getQuartoReserva()[x] = reservaCliente.getQuartoReserva()[y];
                        reservaCliente.getQuartoReserva()[y] = decrescenteQuarto;

                        //Dias
                        //Metodo bubble sort que realiza a troca das posições de cada um dos dias
                        int decrescenteDias = reservaCliente.getDiasReserva()[x];
                        reservaCliente.getDiasReserva()[x] = reservaCliente.getDiasReserva()[y];
                        reservaCliente.getDiasReserva()[y] = decrescenteDias;

                        //Valor
                        //Metodo bubble sort que realiza a troca das posições de cada um dos valores da diaria de cada reserva
                        Double decrescenteValor = reservaCliente.getValorReserva()[x];
                        reservaCliente.getValorReserva()[x] = reservaCliente.getValorReserva()[y];
                        reservaCliente.getValorReserva()[y] = decrescenteValor;
                    }

                }
                //Estrutura condicional que após a troca de cada posição ele retornará apenas os valores que possuem cadastro e não os nulos
                if(reservaCliente.getnomeReserva()[x] != null) {
                    System.out.println("\nOs nome são: " + reservaCliente.getnomeReserva()[x] + ", o tipo de quarto do hospede: " + reservaCliente.getQuartoReserva()[x] + ", A quantidade de dias que o cliente reservou é: " + reservaCliente.getDiasReserva()[x] + ", O valor da reserva é: " + reservaCliente.getValorReserva()[x] + "\n");
                }
        }
        //Parametro que retorna ao menu principal depois de executar a listagem
        System.out.println();
        menuPrincipal(reservaCliente, sc);
    }
}
