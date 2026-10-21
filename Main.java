import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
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
            System.out.print("\nDigite o nome do cliente: ");
            String cliente = scanner.nextLine();

            System.out.print("Digite a quantidade de serviços deste cliente: ");
            int quantidadeServicos = scanner.nextInt();

            if (quantidadeServicos <= 0) {
                System.out.println("A quantidade de serviços deve ser maior que zero.");
                scanner.close();
                return;
            }

            resumoAtendimentos.append("\nCliente: ").append(cliente)
                    .append("\nQuantidade de serviços: ").append(quantidadeServicos);

            for (int i = 1; i <= quantidadeServicos; i++) {
                System.out.println("\nServiço " + i);
                System.out.print("Digite o tipo de veículo (1 - pequeno, 2 - médio, 3 - grande): ");
                int tipoVeiculo = scanner.nextInt();

                if (tipoVeiculo < 1 || tipoVeiculo > 3) {
                    System.out.println("Tipo de veículo inválido.");
                    scanner.close();
                    return;
                }

                System.out.print("Digite o tipo de serviço (1 - lavagem externa, 2 - lavagem externa + interna, 3 - lavagem externa + interna + cera): ");
                int tipoServico = scanner.nextInt();

                if (tipoServico < 1 || tipoServico > 3) {
                    System.out.println("Tipo de serviço inválido.");
                    scanner.close();
                    return;
                }

                String descricaoVeiculo;
                if (tipoVeiculo == 1) {
                    descricaoVeiculo = "pequeno";
                    atendimentosPequenos++;
                } else if (tipoVeiculo == 2) {
                    descricaoVeiculo = "médio";
                    atendimentosMedios++;
                } else {
                    descricaoVeiculo = "grande";
                    atendimentosGrandes++;
                }

                String descricaoServico;
                int valorServico;
                if (tipoServico == 1) {
                    descricaoServico = "lavagem externa";
                    lavagensExternas++;
                    valorServico = 80 + (tipoVeiculo - 1) * 20;
                } else if (tipoServico == 2) {
                    descricaoServico = "lavagem externa + interna";
                    lavagensExternasInternas++;
                    valorServico = 100 + (tipoVeiculo - 1) * 20;
                } else {
                    descricaoServico = "lavagem externa + interna + cera";
                    lavagensComCera++;
                    valorServico = 120 + (tipoVeiculo - 1) * 20;
                }

                quantidadeTotalServicos++;
                valorTotal += valorServico;

                resumoAtendimentos.append("\n  Serviço ").append(i)
                        .append(": veículo ").append(descricaoVeiculo)
                        .append(", ").append(descricaoServico)
                        .append(" - R$ ").append(valorServico);
            }

            System.out.print("\nDeseja cadastrar outro cliente? (1 - sim, 2 - não): ");
            adicionarCliente = scanner.nextInt();
            while (adicionarCliente != 1 && adicionarCliente != 2) {
                System.out.print("Opção inválida. Digite 1 para sim ou 2 para não: ");
                adicionarCliente = scanner.nextInt();
            }
            scanner.nextLine();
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

        scanner.close();
    }
}
