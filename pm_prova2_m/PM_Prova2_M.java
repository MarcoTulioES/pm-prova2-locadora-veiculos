package pm_prova2_m;

import java.util.List;
import java.util.Scanner;

public class PM_Prova2_M {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Locadora locadora = new Locadora();

    public static void main(String[] args) {

        criarDadosIniciais();

        int opcao;

        do {

            exibirMenu();

            opcao = lerInteiro("Escolha uma opcao: ");

            System.out.println();

            switch (opcao) {

                case 1:
                    associarVeiculo();
                    break;

                case 2:
                    locadora.exibirVeiculos();
                    break;

                case 3:
                    locadora.exibirAlugueis();
                    break;

                case 4:
                    locadora.exibirVeiculosDisponiveis();
                    break;

                case 5:
                    avaliarObjeto();
                    break;

                case 6:
                    realizarInspecao();
                    break;

                case 7:
                    removerVeiculosEmManutencao();
                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opcao invalida.");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void criarDadosIniciais() {

        Carro carro = new Carro(
                "ABC1D23",
                "Fiat Argo",
                2023,
                150.00,
                25000,
                StatusVeiculo.DISPONIVEL,
                4
        );

        Moto moto = new Moto(
                "DEF4G56",
                "Honda CG 160",
                2024,
                80.00,
                12000,
                StatusVeiculo.MANUTENCAO,
                160
        );

        Van van = new Van(
                "HIJ7K89",
                "Mercedes-Benz Sprinter",
                2022,
                350.00,
                45000,
                StatusVeiculo.DISPONIVEL,
                15
        );

        AluguelBasico aluguelBasico = new AluguelBasico(
                "Joao Silva",
                3,
                0.00,
                StatusAluguel.ATIVO
        );

        AluguelExecutivo aluguelExecutivo = new AluguelExecutivo(
                "Maria Souza",
                5,
                0.00,
                StatusAluguel.ATIVO
        );

        locadora.cadastrarVeiculo(carro);
        locadora.cadastrarVeiculo(moto);
        locadora.cadastrarVeiculo(van);

        locadora.cadastrarAluguel(aluguelBasico);
        locadora.cadastrarAluguel(aluguelExecutivo);
    }

    private static void exibirMenu() {

        System.out.println();
        System.out.println("====================================");
        System.out.println("       LOCADORA DE VEICULOS");
        System.out.println("====================================");
        System.out.println("1 - Associar veiculo a um aluguel");
        System.out.println("2 - Exibir todos os veiculos");
        System.out.println("3 - Exibir todos os alugueis");
        System.out.println("4 - Exibir veiculos disponiveis");
        System.out.println("5 - Avaliar objetos");
        System.out.println("6 - Realizar inspecao");
        System.out.println("7 - Remover veiculos em manutencao");
        System.out.println("0 - Sair");
        System.out.println("====================================");
    }

    private static int lerInteiro(String mensagem) {

        while (true) {

            System.out.print(mensagem);

            String entrada = scanner.nextLine().trim();

            try {

                return Integer.parseInt(entrada);

            } catch (NumberFormatException e) {

                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }

    private static int selecionarItem(int quantidade,
                                      String mensagem) {

        int escolha = lerInteiro(mensagem);

        if (escolha < 1 || escolha > quantidade) {

            System.out.println("Selecao invalida.");
            return -1;
        }

        return escolha - 1;
    }

    private static void associarVeiculo() {

        List<Aluguel> alugueis = locadora.getAlugueis();

        List<Veiculo> disponiveis =
                locadora.obterVeiculosDisponiveis();

        if (alugueis.isEmpty()) {

            System.out.println("Nenhum aluguel cadastrado.");
            return;
        }

        if (disponiveis.isEmpty()) {

            System.out.println("Nenhum veiculo disponivel.");
            return;
        }

        System.out.println("ALUGUEIS CADASTRADOS:");

        for (int i = 0; i < alugueis.size(); i++) {

            Aluguel aluguel = alugueis.get(i);

            System.out.println((i + 1) + " - "
                    + aluguel.getNomeCliente()
                    + " | " + aluguel.getClass().getSimpleName()
                    + " | " + aluguel.getStatus());
        }

        int indiceAluguel = selecionarItem(
                alugueis.size(),
                "Selecione o aluguel: "
        );

        if (indiceAluguel == -1) {
            return;
        }

        Aluguel aluguel = alugueis.get(indiceAluguel);

        if (aluguel.getStatus() != StatusAluguel.ATIVO) {

            System.out.println("O aluguel selecionado nao esta ativo.");
            return;
        }

        System.out.println();
        System.out.println("VEICULOS DISPONIVEIS:");

        for (int i = 0; i < disponiveis.size(); i++) {

            Veiculo veiculo = disponiveis.get(i);

            System.out.println((i + 1) + " - "
                    + veiculo.getModelo()
                    + " | Placa: " + veiculo.getPlaca());
        }

        int indiceVeiculo = selecionarItem(
                disponiveis.size(),
                "Selecione o veiculo: "
        );

        if (indiceVeiculo == -1) {
            return;
        }

        Veiculo veiculo = disponiveis.get(indiceVeiculo);

        if (locadora.associarVeiculo(aluguel, veiculo)) {

            System.out.println("Veiculo associado com sucesso.");

            System.out.printf(
                    "Valor total do aluguel: R$ %.2f%n",
                    aluguel.getValorTotal()
            );

        } else {

            System.out.println("Nao foi possivel associar o veiculo.");
        }
    }

    private static void avaliarObjeto() {

        List<Avaliavel> avaliaveis = locadora.obterAvaliaveis();

        if (avaliaveis.isEmpty()) {

            System.out.println("Nenhum objeto avaliavel.");
            return;
        }

        System.out.println("OBJETOS AVALIAVEIS:");

        for (int i = 0; i < avaliaveis.size(); i++) {

            Avaliavel objeto = avaliaveis.get(i);

            if (objeto instanceof Veiculo) {

                Veiculo veiculo = (Veiculo) objeto;

                System.out.println((i + 1) + " - "
                        + veiculo.getClass().getSimpleName()
                        + " | " + veiculo.getModelo()
                        + " | " + veiculo.getPlaca());

            } else if (objeto instanceof Aluguel) {

                Aluguel aluguel = (Aluguel) objeto;

                System.out.println((i + 1) + " - "
                        + aluguel.getClass().getSimpleName()
                        + " | Cliente: "
                        + aluguel.getNomeCliente());
            }
        }

        int indice = selecionarItem(
                avaliaveis.size(),
                "Selecione o objeto: "
        );

        if (indice == -1) {
            return;
        }

        int nota = lerInteiro("Digite uma nota de 0 a 10: ");

        while (nota < 0 || nota > 10) {

            System.out.println("Nota invalida.");

            nota = lerInteiro("Digite uma nota de 0 a 10: ");
        }

        avaliaveis.get(indice).avaliar(nota);
    }

    private static void realizarInspecao() {

        List<Veiculo> inspecionaveis =
                locadora.obterVeiculosInspecionaveis();

        if (inspecionaveis.isEmpty()) {

            System.out.println("Nenhum veiculo inspecionavel.");
            return;
        }

        System.out.println("VEICULOS INSPECIONAVEIS:");

        for (int i = 0; i < inspecionaveis.size(); i++) {

            Veiculo veiculo = inspecionaveis.get(i);

            System.out.println((i + 1) + " - "
                    + veiculo.getModelo()
                    + " | Placa: " + veiculo.getPlaca());
        }

        int indice = selecionarItem(
                inspecionaveis.size(),
                "Selecione o veiculo: "
        );

        if (indice == -1) {
            return;
        }

        Inspecionavel veiculo =
                (Inspecionavel) inspecionaveis.get(indice);

        veiculo.realizarInspecao();
    }

    private static void removerVeiculosEmManutencao() {

        int quantidade =
                locadora.removerVeiculosEmManutencao();

        if (quantidade == 0) {

            System.out.println("Nenhum veiculo em manutencao.");

        } else {

            System.out.println(quantidade
                    + " veiculo(s) removido(s) com sucesso.");
        }
    }
}