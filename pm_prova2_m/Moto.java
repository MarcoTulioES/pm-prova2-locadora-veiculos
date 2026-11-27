package pm_prova2_m;

public class Moto extends Veiculo implements Inspecionavel {

    private final int cilindrada;
    private boolean inspecionada;

    public Moto(String placa, String modelo,
                int anoFabricacao, double valorDiaria,
                double quilometragem, StatusVeiculo status,
                int cilindrada) {

        super(placa, modelo, anoFabricacao,
                valorDiaria, quilometragem, status);

        this.cilindrada = cilindrada;
        this.inspecionada = false;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    @Override
    public void realizarInspecao() {

        inspecionada = true;

        System.out.println("Inspecao realizada na moto "
                + getModelo() + ".");
    }

    @Override
    public boolean possuiSeguroEspecial() {
        return false;
    }

    @Override
    public void exibirDetalhes() {

        System.out.println("Tipo: Moto");
        System.out.println("Placa: " + getPlaca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Ano: " + getAnoFabricacao());
        System.out.printf("Diaria: R$ %.2f%n", getValorDiaria());
        System.out.println("Quilometragem: " + getQuilometragem());
        System.out.println("Status: " + getStatus());
        System.out.println("Cilindrada: " + cilindrada + " cc");

        System.out.println("Inspecao: "
                + (inspecionada ? "Realizada" : "Pendente"));
    }
}