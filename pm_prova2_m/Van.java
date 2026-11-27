package pm_prova2_m;

public class Van extends Veiculo
        implements Avaliavel, Inspecionavel {

    private final int quantidadeMaximaPassageiros;
    private int nota;
    private boolean avaliado;
    private boolean inspecionada;

    public Van(String placa, String modelo,
               int anoFabricacao, double valorDiaria,
               double quilometragem, StatusVeiculo status,
               int quantidadeMaximaPassageiros) {

        super(placa, modelo, anoFabricacao,
                valorDiaria, quilometragem, status);

        this.quantidadeMaximaPassageiros =
                quantidadeMaximaPassageiros;

        this.avaliado = false;
        this.inspecionada = false;
    }

    public int getQuantidadeMaximaPassageiros() {
        return quantidadeMaximaPassageiros;
    }

    @Override
    public void avaliar(int nota) {

        if (nota < 0 || nota > 10) {
            System.out.println("Nota invalida.");
            return;
        }

        this.nota = nota;
        this.avaliado = true;

        System.out.println("Van avaliada com sucesso.");
    }

    @Override
    public void realizarInspecao() {

        inspecionada = true;

        System.out.println("Inspecao realizada na van "
                + getModelo() + ".");
    }

    @Override
    public boolean possuiSeguroEspecial() {
        return false;
    }

    @Override
    public void exibirDetalhes() {

        System.out.println("Tipo: Van");
        System.out.println("Placa: " + getPlaca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Ano: " + getAnoFabricacao());
        System.out.printf("Diaria: R$ %.2f%n", getValorDiaria());
        System.out.println("Quilometragem: " + getQuilometragem());
        System.out.println("Status: " + getStatus());

        System.out.println("Capacidade maxima: "
                + quantidadeMaximaPassageiros + " passageiros");

        System.out.println("Avaliacao: "
                + (avaliado ? String.valueOf(nota) : "Nao avaliado"));

        System.out.println("Inspecao: "
                + (inspecionada ? "Realizada" : "Pendente"));
    }
}