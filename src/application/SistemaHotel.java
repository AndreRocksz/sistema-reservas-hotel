package application;

import model.Reserva;
import service.GerenciadorReservas;

import java.util.Scanner;
import java.util.Locale;

public class SistemaHotel {
    static void main(String [] args) {

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.forLanguageTag("pt-BR"));

        //Vetor fixo com capacidade para 10 reservas
        Reserva[] reservas = new Reserva[10];

        GerenciadorReservas gerenciador =
                new GerenciadorReservas(reservas);

        int opcao;

        System.out.println("=================================");
        System.out.println("  SISTEMA DE RESERVAS DE HOTEL");
        System.out.println("=================================");

        do {
            exibirMenu(gerenciador);

            opcao = lerInteiro(scanner, "Escolha uma opção: ");

            switch (opcao) {

                case 1:
                    novaReserva(scanner, gerenciador);
                    break;

                case 2:
                    gerenciador.listarReservas();
                    break;

                case 3:
                    buscarReserva(scanner, gerenciador);
                    break;

                case 4:
                    gerenciador.ordenarReservas();
                    break;

                case 5:
                    System.out.println(
                            "/nSistema encerrado. Até logo!"
                    );
                    break;

                default:
                    System.out.println(
                            "Opção inválida. Escolha de 1 a 5."
                    );
            }

        } while (opcao != 5);

        scanner.close();
    }

    // Exibe o menu principal
    private static void exibirMenu(
            GerenciadorReservas gerenciador) {

        System.out.println("\n========== MENU PRINCIPAL ==========");

        System.out.println(
                "Reservas cadastradas: " +
                        gerenciador.getQuantidadeReservas() + "/" +
                        gerenciador.getCapacidade()
        );

        System.out.println("------------------------------------");
        System.out.println("1 - Nova reserva");
        System.out.println("2 - Listar reservas");
        System.out.println("3 - Buscar reserva por nome do hóspede");
        System.out.println("4 - Ordenar reservas por número de dias");
        System.out.println("5 - Sair");
        System.out.println("------------------------------------");

    }

    //Coleta os dados e solicita a confirmação da reserva
    private static void novaReserva(
            Scanner scanner,
            GerenciadorReservas gerenciador){

        if (gerenciador.hotelLotado()) {
            System.out.println(
                    "Hotel Lotado! Não há vagas para novas reservas.");

            return;
        }

        System.out.println("\n========== NOVA RESERVA ==========");

        String nomeHospede;

        do {
            System.out.println("Nome do hóspede: ");
            nomeHospede = scanner.nextLine().trim();

            if (nomeHospede.isEmpty()) {
                System.out.println("O nome do hóspede não pode estar vazio.");
            }
        } while (nomeHospede.isEmpty());

        String tipoQuarto = selecionarQuarto(scanner);

        int numeroDias;

        do {
            numeroDias = lerInteiro(
                    scanner, "Número de dias de estadia: "
            );

            if(numeroDias < 1) {
                System.out.println("A estadia deve possuir pelo menos um dia.");
            }
        } while (numeroDias < 1);

        double valorDiaria;

        do {
            valorDiaria = lerDouble(
                    scanner, "Valor da diária (R$): "
            );

            if (valorDiaria <= 0 || !Double.isFinite(valorDiaria)) {
                System.out.println("Informe um valor válido e maior que zero.");
            }
        } while (valorDiaria <= 0 || !Double.isFinite(valorDiaria));

        Reserva reserva = new Reserva(
                nomeHospede,
                tipoQuarto,
                numeroDias,
                valorDiaria
        );

        System.out.println("\n========== RESUMO DA RESERVA ==========");
        System.out.println(reserva.toString());

        int confirmacao;

        do {
            System.out.println("\nDeseja confirmar a reserva?");
            System.out.println("1 - Sim");
            System.out.println("2 - Não");

            confirmacao = lerInteiro(scanner, "Escolha uma opção: ");

            switch(confirmacao) {

                case 1:
                    if (gerenciador.cadastroReserva(reserva)) {
                        System.out.println("Reserva cadastrada com sucesso!");
                    } else {
                        System.out.println("Não foi possível cadastrar a reserva.");
                    }
                    break;

                case 2:
                    System.out.println("Reserva cancelada.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        } while (confirmacao !=1 && confirmacao != 2);
    }

    // Permite selecionar um tipo de quarto válido
    private static String selecionarQuarto(Scanner scanner) {
        int opcao;
        String tipoQuarto = "";

        do {
            System.out.println("\nTipos de quarto disponíveis: ");
            System.out.println("1 - Standard ");
            System.out.println("2 - Luxo ");
            System.out.println("3 - Presidencial ");

            opcao = lerInteiro(scanner, "Selecione o quarto: ");

            switch (opcao) {

                case 1:
                    tipoQuarto = "Standard";
                    break;

                case 2:
                    tipoQuarto = "Luxo";
                    break;

                case 3:
                    tipoQuarto = "Presidencial";
                    break;

                default:
                    System.out.println("Tipo de quarto inválido.");
            }
        } while (opcao < 1 || opcao > 3);

        return tipoQuarto;
    }

    // Realiza a busca por nome
    private static void buscarReserva(
            Scanner scanner,
            GerenciadorReservas gerenciador) {

        if (gerenciador.getQuantidadeReservas() == 0) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }

        System.out.println("\n========== BUSCAR RESERVA ==========");

        System.out.println("Digite o nome ou parte do nome: ");
        String nomeBusca = scanner.nextLine();

        gerenciador.buscarReserva(nomeBusca);
    }

    // Impede que entradas não inteiras interrompam o sistema
    private static int lerInteiro(
            Scanner scanner, String mensagem) {

        System.out.println(mensagem);

        while (!scanner.hasNextInt()) {
            scanner.nextLine();

            System.out.println("Entrada inválida. Digite um número inteiro.");

            System.out.println(mensagem);
        }

        int numero = scanner.nextInt();
        scanner.nextLine();

        return numero;
    }
    // Valida entradas numéricas com casas decimais
    private static double lerDouble(
            Scanner scanner, String mensagem) {

        System.out.println(mensagem);

        while (!scanner.hasNextDouble()) {
            scanner.nextLine();

            System.out.println("Entrada inválida. Digite um valor numérico.");

            System.out.println(mensagem);
        }

        double numero = scanner.nextDouble();
        scanner.nextLine();

        return numero;
    }
}
