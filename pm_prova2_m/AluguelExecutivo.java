package pm_prova2_m;

public class AluguelExecutivo extends Aluguel
        implements Avaliavel {

    private int nota;
    private boolean avaliado;

    public AluguelExecutivo(String nomeCliente,
                            int quantidadeDias,
                            double valorTotal,
                            StatusAluguel status) {

        super(nomeCliente, quantidadeDias, valorTotal, status);

        this.avaliado = false;
    }

    public boolean possuiMotoristaParticular() {
        return true;
    }

    @Override
    public boolean possuiSeguroIncluso() {
        return false;
    }

    @Override
    public void avaliar(int nota) {

        if (nota < 0 || nota > 10) {
            System.out.println("Nota invalida.");
            return;
        }

        this.nota = nota;
        this.avaliado = true;

        System.out.println("Aluguel executivo avaliado com sucesso.");
    }

    @Override
    public void exibirDetalhes() {

        System.out.println("Tipo de aluguel: Executivo");

        exibirDadosComuns();

        System.out.println("Quilometragem: Ilimitada");
        System.out.println("Motorista particular: Sim");

        System.out.println("Avaliacao: "
                + (avaliado ? String.valueOf(nota) : "Nao avaliado"));
    }
}