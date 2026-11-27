package pm_prova2_m;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Aluguel {

    private String nomeCliente;
    private int quantidadeDias;
    private double valorTotal;
    private StatusAluguel status;
    private final List<Veiculo> veiculos;

    public Aluguel(String nomeCliente, int quantidadeDias,
                   double valorTotal, StatusAluguel status) {

        this.nomeCliente = nomeCliente;
        this.quantidadeDias = quantidadeDias;
        this.valorTotal = valorTotal;
        this.status = status;
        this.veiculos = new ArrayList<>();
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public int getQuantidadeDias() {
        return quantidadeDias;
    }

    public void setQuantidadeDias(int quantidadeDias) {
        this.quantidadeDias = quantidadeDias;
        calcularValorTotal();
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public StatusAluguel getStatus() {
        return status;
    }

    public void setStatus(StatusAluguel status) {
        this.status = status;
    }

    public List<Veiculo> getVeiculos() {
        return Collections.unmodifiableList(veiculos);
    }

    public boolean adicionarVeiculo(Veiculo veiculo) {

        if (veiculo == null
                || status != StatusAluguel.ATIVO
                || veiculo.getStatus() != StatusVeiculo.DISPONIVEL
                || veiculos.contains(veiculo)) {

            return false;
        }

        veiculos.add(veiculo);
        veiculo.setStatus(StatusVeiculo.ALUGADO);

        calcularValorTotal();

        return true;
    }

    private void calcularValorTotal() {

        valorTotal = 0;

        for (Veiculo veiculo : veiculos) {
            valorTotal += veiculo.getValorDiaria()
                    * quantidadeDias;
        }
    }

    protected void exibirDadosComuns() {

        System.out.println("Cliente: " + nomeCliente);
        System.out.println("Quantidade de dias: " + quantidadeDias);
        System.out.printf("Valor total: R$ %.2f%n", valorTotal);
        System.out.println("Status: " + status);

        System.out.println("Seguro incluso: "
                + (possuiSeguroIncluso() ? "Sim" : "Nao"));

        System.out.println("Veiculos associados:");

        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veiculo associado.");
        } else {

            for (Veiculo veiculo : veiculos) {

                System.out.println("- "
                        + veiculo.getModelo()
                        + " | Placa: "
                        + veiculo.getPlaca());
            }
        }
    }

    public abstract void exibirDetalhes();

    public abstract boolean possuiSeguroIncluso();
}