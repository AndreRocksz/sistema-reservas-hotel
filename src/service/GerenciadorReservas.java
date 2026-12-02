package service;

import model.Reserva;
import java.util.Locale;

public class GerenciadorReservas {

    private final Reserva[] reservas;
    private int quantidadeReservas;

    // Recebe o vetor criado na classe principal
    public GerenciadorReservas(Reserva[] reservas) {
        this.reservas = reservas;
        this.quantidadeReservas = 0;
    }

    public int getQuantidadeReservas() {
        return this.quantidadeReservas;
    }

    public int getCapacidade() {
        return this.reservas.length;
    }

    public boolean hotelLotado() {
        return this.quantidadeReservas >= this.reservas.length;
    }

    // Armazena uma nova reserva no vetor
    public boolean cadastroReserva(Reserva reserva) {
        if (hotelLotado() || reserva == null) {
            return false;
        }

        this.reservas[this.quantidadeReservas] = reserva;
        this.quantidadeReservas++;

        return true;
    }

    // Lista todas as reservas cadastradas
    public void listarReservas() {
        if (this.quantidadeReservas == 0) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }

        System.out.println("\n===== RESERVAS CADASTRADAS =====");

        for (int i = 0; i < this.quantidadeReservas; i++) {
            System.out.println("\nReserva " + (i + 1));
            System.out.println("-------------------------------");
            System.out.println(this.reservas[i].toString());
        }
    }

    //Buscas reservas por parte do nome do hóspede
    public void buscarReserva(String nomeBusca) {
        if(this.quantidadeReservas == 0) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }
        if (nomeBusca == null || nomeBusca.isBlank()) {
            System.out.println("Informe um nome válido.");
            return;
        }

        boolean encontrou = false;

        String busca = nomeBusca.trim().toLowerCase(Locale.ROOT);

        for (int i = 0; i < this.quantidadeReservas; i++) {

            String nomeHospede = this.reservas[i]
                    .getNomeHospede()
                    .toLowerCase(Locale.ROOT);

            if (nomeHospede.contains(busca)) {
                System.out.println("\n-------------------------------");
                System.out.println(this.reservas[i].toString());

                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhuma reserva encontrada.");
        }

    }

    // Ordena as reservas por dias, em ordem decrescente
    // Algoritmo Bubble Sort
    public void ordenarReservas() {
        if(this.quantidadeReservas == 0) {
            System.out.println("Nenhuma reserva cadastrada");
            return;
        }

        for (int i = 0; i < this.quantidadeReservas - 1; i++) {

            boolean houveTroca = false;

            for (int j = 0;
                  j < this.quantidadeReservas - 1 - i;
                  j++) {
                if (this.reservas[j].getNumeroDias() <
                    this.reservas[j + 1].getNumeroDias()) {

                    Reserva temporaria = this.reservas[j];

                    this.reservas[j] = this.reservas[j + 1];
                    this.reservas[j + 1] = temporaria;

                    houveTroca = true;
                }

            }

            if (!houveTroca) {
                break;
            }
        }

        System.out.println(
                "\nReservas ordenadas por dias de estadia!"
        );

        listarReservas();
    }
}
