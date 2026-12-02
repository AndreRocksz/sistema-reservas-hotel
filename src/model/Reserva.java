package model;

public class Reserva {

    private String nomeHospede;
    private String tipoQuarto;
    private int numeroDias;
    private double valorDiaria;

    //Construtor completo
    public Reserva(String nomeHospede, String tipoQuarto,
                   int numeroDias, double valorDiaria) {

        this.setNomeHospede(nomeHospede);
        this.setTipoQuarto(tipoQuarto);
        this.setNumeroDias(numeroDias);
        this.setValorDiaria(valorDiaria);
    }

    // Getters e Setters
    public String getNomeHospede() {
        return this.nomeHospede;
    }

    public void setNomeHospede(String nomeHospede) {
        if (nomeHospede == null || nomeHospede.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do hóspede não pode estar vazio."
            );
        }

        this.nomeHospede = nomeHospede.trim();
    }

    public String getTipoQuarto() {
        return this.tipoQuarto;
    }

    public void setTipoQuarto(String tipoQuarto) {
        if ("Standard".equalsIgnoreCase(tipoQuarto)) {
            this.tipoQuarto = "Standard";
        } else if ("Luxo".equalsIgnoreCase(tipoQuarto)) {
            this.tipoQuarto = "Luxo";
        } else if ("Presidencial".equalsIgnoreCase(tipoQuarto)) {
            this.tipoQuarto = "Presidencial";
        } else {
            throw new IllegalArgumentException(
                    "Tipo de quarto inválido."
            );
        }
    }

    public int getNumeroDias() {
        return this.numeroDias;
    }

    public void setNumeroDias(int numeroDias) {
        if (numeroDias < 1) {
            throw new IllegalArgumentException(
                    "A estadia deve possuir pelo menos um dia."
            );
        }
        this.numeroDias = numeroDias;
    }

    public double getValorDiaria() {
        return this.valorDiaria;
    }

    public void setValorDiaria(double valorDiaria) {
        if (valorDiaria <= 0|| !Double.isFinite(valorDiaria)) {
            throw new IllegalArgumentException(
                    "O valor da diária deve ser maior que zero e finito."
            );
        }

        this.valorDiaria = valorDiaria;
    }

    // Calcular o valor total da hospedagem
    public double calcularValorTotal() {
        return this.numeroDias * this.valorDiaria;
    }

    // Representação textual da reserva

    public String toString() {
        return String.format(
                "Hóspede: %s%n" +
                        "Tipo de quarto: %s%n" +
                        "Dias de estadia: %d%n" +
                        "Valor da diária: R$ %.2f%n" +
                        "Valor total: R$ %.2f",
                this.nomeHospede,
                this.tipoQuarto,
                this.numeroDias,
                this.valorDiaria,
                calcularValorTotal()
        );
    }
}
