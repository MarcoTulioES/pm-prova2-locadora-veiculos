package pm_prova2_m;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Locadora {

    private final List<Veiculo> veiculos;
    private final List<Aluguel> alugueis;

    public Locadora() {

        veiculos = new ArrayList<>();
        alugueis = new ArrayList<>();
    }

    public void cadastrarVeiculo(Veiculo veiculo) {
        veiculos.add(veiculo);
    }

    public void cadastrarAluguel(Aluguel aluguel) {
        alugueis.add(aluguel);
    }

    public List<Veiculo> getVeiculos() {
        return Collections.unmodifiableList(veiculos);
    }

    public List<Aluguel> getAlugueis() {
        return Collections.unmodifiableList(alugueis);
    }

    public boolean associarVeiculo(Aluguel aluguel,
                                   Veiculo veiculo) {

        if (!alugueis.contains(aluguel)
                || !veiculos.contains(veiculo)) {

            return false;
        }

        return aluguel.adicionarVeiculo(veiculo);
    }

    public void exibirVeiculos() {

        if (veiculos.isEmpty()) {

            System.out.println("Nenhum veiculo cadastrado.");
            return;
        }

        for (Veiculo veiculo : veiculos) {

            System.out.println("----------------------------");
            veiculo.exibirDetalhes();
        }
    }

    public void exibirAlugueis() {

        if (alugueis.isEmpty()) {

            System.out.println("Nenhum aluguel cadastrado.");
            return;
        }

        for (Aluguel aluguel : alugueis) {

            System.out.println("----------------------------");
            aluguel.exibirDetalhes();
        }
    }

    public List<Veiculo> obterVeiculosDisponiveis() {

        List<Veiculo> disponiveis = new ArrayList<>();

        for (Veiculo veiculo : veiculos) {

            if (veiculo.getStatus() == StatusVeiculo.DISPONIVEL) {

                disponiveis.add(veiculo);
            }
        }

        return disponiveis;
    }

    public void exibirVeiculosDisponiveis() {

        List<Veiculo> disponiveis = obterVeiculosDisponiveis();

        if (disponiveis.isEmpty()) {

            System.out.println("Nenhum veiculo disponivel.");
            return;
        }

        for (Veiculo veiculo : disponiveis) {

            System.out.println("----------------------------");
            veiculo.exibirDetalhes();
        }
    }

    public List<Avaliavel> obterAvaliaveis() {

        List<Avaliavel> avaliaveis = new ArrayList<>();

        for (Veiculo veiculo : veiculos) {

            if (veiculo instanceof Avaliavel) {

                avaliaveis.add((Avaliavel) veiculo);
            }
        }

        for (Aluguel aluguel : alugueis) {

            if (aluguel instanceof Avaliavel) {

                avaliaveis.add((Avaliavel) aluguel);
            }
        }

        return avaliaveis;
    }

    public List<Veiculo> obterVeiculosInspecionaveis() {

        List<Veiculo> inspecionaveis = new ArrayList<>();

        for (Veiculo veiculo : veiculos) {

            if (veiculo instanceof Inspecionavel) {

                inspecionaveis.add(veiculo);
            }
        }

        return inspecionaveis;
    }

    public int removerVeiculosEmManutencao() {

        int quantidadeAnterior = veiculos.size();

        veiculos.removeIf(veiculo ->
                veiculo.getStatus() == StatusVeiculo.MANUTENCAO);

        return quantidadeAnterior - veiculos.size();
    }
}