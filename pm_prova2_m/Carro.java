package pm_prova2_m;

public class Carro extends Veiculo implements Avaliavel {

    private final int quantidadePortas;
    private int nota;
    private boolean avaliado;

    public Carro(String placa, String modelo,
                 int anoFabricacao, double valorDiaria,
                 double quilometragem, StatusVeiculo status,
                 int quantidadePortas) {

        super(placa, modelo, anoFabricacao,
                valorDiaria, quilometragem, status);

        this.quantidadePortas = quantidadePortas;
        this.avaliado = false;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    @Override
    public void avaliar(int nota) {

        if (nota < 0 || nota > 10) {
            System.out.println("Nota invalida.");
            return;
        }

        this.nota = nota;
        this.avaliado = true;

        System.out.println("Carro avaliado com sucesso.");
    }

    @Override
    public boolean possuiSeguroEspecial() {
        return false;
    }

    @Override
    public void exibirDetalhes() {

        System.out.println("Tipo: Carro");
        System.out.println("Placa: " + getPlaca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Ano: " + getAnoFabricacao());
        System.out.printf("Diaria: R$ %.2f%n", getValorDiaria());
        System.out.println("Quilometragem: " + getQuilometragem());
        System.out.println("Status: " + getStatus());
        System.out.println("Quantidade de portas: " + quantidadePortas);

        System.out.println("Avaliacao: "
                + (avaliado ? String.valueOf(nota) : "Nao avaliado"));
    }
}