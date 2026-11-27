package pm_prova2_m;

public class AluguelBasico extends Aluguel {

    private static final int LIMITE_KM_DIARIO = 100;

    public AluguelBasico(String nomeCliente,
                         int quantidadeDias,
                         double valorTotal,
                         StatusAluguel status) {

        super(nomeCliente, quantidadeDias, valorTotal, status);
    }

    public int getLimiteKmDiario() {
        return LIMITE_KM_DIARIO;
    }

    public int getLimiteKmTotal() {
        return LIMITE_KM_DIARIO * getQuantidadeDias();
    }

    @Override
    public boolean possuiSeguroIncluso() {
        return false;
    }

    @Override
    public void exibirDetalhes() {

        System.out.println("Tipo de aluguel: Basico");

        exibirDadosComuns();

        System.out.println("Limite diario: "
                + LIMITE_KM_DIARIO + " km");

        System.out.println("Limite total: "
                + getLimiteKmTotal() + " km");
    }
}