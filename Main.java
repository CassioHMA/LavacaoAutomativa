import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        int quantidadeTotalServicos = 0;
        int valorTotal = 0;
        int atendimentosPequenos = 0;
        int atendimentosMedios = 0;
        int atendimentosGrandes = 0;
        int lavagensExternas = 0;
        int lavagensExternasInternas = 0;
        int lavagensComCera = 0;
        StringBuilder resumoAtendimentos = new StringBuilder();
        int adicionarCliente;

        do {
            String cliente;
            do {
                System.out.print("\nDigite o nome do cliente: ");
                cliente = scanner.nextLine().trim();
                if (cliente.isEmpty()) {
                    System.out.println("O nome do cliente não pode ficar vazio.");
                }
            } while (cliente.isEmpty());

            int quantidadeServicos;
            do {
                quantidadeServicos = lerInteiro(scanner,
                        "Digite a quantidade de serviços deste cliente: ");
                if (quantidadeServicos <= 0) {
                    System.out.println("A quantidade de serviços deve ser maior que zero.");
                }
            } while (quantidadeServicos <= 0);

            resumoAtendimentos.append("\nCliente: ").append(cliente)
                    .append("\nQuantidade de serviços: ").append(quantidadeServicos);

            for (int i = 1; i <= quantidadeServicos; i++) {
                System.out.println("\nServiço " + i);
                int tipoVeiculo = lerOpcao(scanner,
                        "Digite o tipo de veículo (1 - pequeno, 2 - médio, 3 - grande): ", 1, 3);
                int tipoServico = lerOpcao(scanner,
                        "Digite o tipo de serviço (1 - lavagem externa, 2 - lavagem externa + interna, 3 - lavagem externa + interna + cera): ",
                        1, 3);

                switch (tipoVeiculo) {
                    case 1 -> System.out.println("Veículo pequeno selecionado.");
                    case 2 -> System.out.println("Veículo médio selecionado.");
                    case 3 -> System.out.println("Veículo grande selecionado.");
                }        

                String descricaoVeiculo;
                switch (tipoVeiculo) {
                    case 1 -> {
                        descricaoVeiculo = "pequeno";
                        atendimentosPequenos++;
                    }
                    case 2 -> {
                        descricaoVeiculo = "médio";
                        atendimentosMedios++;
                    }
                    default -> {
                        descricaoVeiculo = "grande";
                        atendimentosGrandes++;
                    }
                }

                String descricaoServico;
                int valorServico;
                switch (tipoServico) {
                    case 1 -> {
                        descricaoServico = "lavagem externa";
                        lavagensExternas++;
                        valorServico = 80 + (tipoVeiculo - 1) * 20;
                    }
                    case 2 -> {
                        descricaoServico = "lavagem externa + interna";
                        lavagensExternasInternas++;
                        valorServico = 100 + (tipoVeiculo - 1) * 20;
                    }
                    default -> {
                        descricaoServico = "lavagem externa + interna + cera";
                        lavagensComCera++;
                        valorServico = 120 + (tipoVeiculo - 1) * 20;
                    }
                }

                quantidadeTotalServicos++;
                valorTotal += valorServico;

                resumoAtendimentos.append("\n  Serviço ").append(i)
                        .append(": veículo ").append(descricaoVeiculo)
                        .append(", ").append(descricaoServico)
                        .append(" - R$ ").append(valorServico);
            }

            adicionarCliente = lerOpcao(scanner,
                    "\nDeseja cadastrar outro cliente? (1 - sim, 2 - não): ", 1, 2);
        } while (adicionarCliente == 1);

        System.out.println("\nResumo dos atendimentos:");
        System.out.println(resumoAtendimentos);
        System.out.println("\nQuantidade total de serviços: " + quantidadeTotalServicos);
        System.out.println("Valor total: R$ " + valorTotal);

        System.out.println("\nPercentual de atendimentos por tipo de veículo:");
        System.out.printf("- Pequeno: %d atendimento(s) (%.1f%%)%n",
                atendimentosPequenos, atendimentosPequenos * 100.0 / quantidadeTotalServicos);
        System.out.printf("- Médio: %d atendimento(s) (%.1f%%)%n",
                atendimentosMedios, atendimentosMedios * 100.0 / quantidadeTotalServicos);
        System.out.printf("- Grande: %d atendimento(s) (%.1f%%)%n",
                atendimentosGrandes, atendimentosGrandes * 100.0 / quantidadeTotalServicos);

        System.out.println("\nPercentual de serviços realizados:");
        System.out.printf("- Lavagem externa: %d vez(es) (%.1f%%)%n",
                lavagensExternas, lavagensExternas * 100.0 / quantidadeTotalServicos);
        System.out.printf("- Lavagem externa + interna: %d vez(es) (%.1f%%)%n",
                lavagensExternasInternas, lavagensExternasInternas * 100.0 / quantidadeTotalServicos);
        System.out.printf("- Lavagem externa + interna + cera: %d vez(es) (%.1f%%)%n",
                lavagensComCera, lavagensComCera * 100.0 / quantidadeTotalServicos);

        int maxAtendimentos = Math.max(atendimentosPequenos,
                Math.max(atendimentosMedios, atendimentosGrandes));
        System.out.print("\nTipo(s) de veículo com mais atendimentos: ");
        boolean primeiro = true;
        if (atendimentosPequenos == maxAtendimentos) {
            System.out.print("pequeno (" + maxAtendimentos + ")");
            primeiro = false;
        }
        if (atendimentosMedios == maxAtendimentos) {
            if (!primeiro) {
                System.out.print(", ");
            }
            System.out.print("médio (" + maxAtendimentos + ")");
            primeiro = false;
        }
        if (atendimentosGrandes == maxAtendimentos) {
            if (!primeiro) {
                System.out.print(", ");
            }
            System.out.print("grande (" + maxAtendimentos + ")");
        }
        System.out.println();

        int maxServicos = Math.max(lavagensExternas,
                Math.max(lavagensExternasInternas, lavagensComCera));
        System.out.print("Serviço(s) mais realizado(s): ");
        primeiro = true;
        if (lavagensExternas == maxServicos) {
            System.out.print("lavagem externa (" + maxServicos + ")");
            primeiro = false;
        }
        if (lavagensExternasInternas == maxServicos) {
            if (!primeiro) {
                System.out.print(", ");
            }
            System.out.print("lavagem externa + interna (" + maxServicos + ")");
            primeiro = false;
        }
        if (lavagensComCera == maxServicos) {
            if (!primeiro) {
                System.out.print(", ");
            }
            System.out.print("lavagem externa + interna + cera (" + maxServicos + ")");
        }
        System.out.println();

        }
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private static int lerOpcao(Scanner scanner, String mensagem, int minimo, int maximo) {
        while (true) {
            int valor = lerInteiro(scanner, mensagem);
            if (valor >= minimo && valor <= maximo) {
                return valor;
            }
            System.out.printf("Opção inválida. Digite um valor entre %d e %d.%n", minimo, maximo);
        }
    }
}
