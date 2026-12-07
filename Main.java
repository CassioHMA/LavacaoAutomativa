import java.util.Scanner;

public class Main {
    static final double[][] TABELA_PRECOS = {
            {80, 100, 120},
            {100, 120, 140},
            {120, 140, 160}
    };

    static final String[] TIPOS_VEICULO = {
            "Pequeno (populares)",
            "Médio (SUV e picape)",
            "Grande (van e micro-ônibus)"
    };

    static final String[] SERVICOS = {
            "Lavação externa",
            "Lavação externa + interna",
            "Lavação externa + interna + cera"
    };

    static final String[] RELATORIOS = {
            "RELATÓRIO GERAL - TODOS OS ATENDIMENTOS",
            "RELATÓRIO POR TIPO DE VEÍCULO"
    };

    static final int CAPACIDADE = 1000;
    
    static String[] nomes = new String[CAPACIDADE];
    static int[] tipos = new int[CAPACIDADE];
    static int[] servicos = new int[CAPACIDADE];
    static double[] valores = new double[CAPACIDADE];
    static int[] numeroCliente = new int[CAPACIDADE];

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int total = 0;         
        int inicioCliente = 0;  
        int totalClientes = 0;

        int opcao = 2;
        while (opcao != 3) {

            if (opcao == 2) {
                System.out.println("\nCadastro de clientes");

                int novoCliente = 1;
                while (novoCliente == 1) {
                    if (total >= CAPACIDADE) {
                        System.out.println("\nCapacidade máxima de atendimentos atingida.");
                        break;
                    }

                    inicioCliente = total;
                    totalClientes++;

                    System.out.println("\nNovo cliente");
                    String nome = lerNome(scanner);

                    int limite = CAPACIDADE - total;
                    int quantidade = lerOpcao(scanner,
                            "Número de atendimentos para este cliente: ", 1, limite);

                    for (int i = 1; i <= quantidade; i++) {
                        System.out.println("\nAtendimento " + i + " de " + quantidade + " - " + nome);

                        nomes[total] = nome;
                        numeroCliente[total] = totalClientes;

                        imprimirMenu("Tipo do veículo:", TIPOS_VEICULO);
                        tipos[total] = lerOpcao(scanner, "Escolha o tipo (1 a 3): ", 1, 3);

                        imprimirMenu("Serviço:", SERVICOS);
                        servicos[total] = lerOpcao(scanner, "Escolha o serviço (1 a 3): ", 1, 3);

                        valores[total] = calcularValor(tipos[total], servicos[total]);

                        total++;
                    }

                    imprimirRelatorioCliente(nome, inicioCliente, total);

                    novoCliente = lerOpcao(scanner,
                            "\nDeseja cadastrar um novo cliente? (1 - sim, 2 - não): ", 1, 2);
                }
            }  

        
                 escolherRelatorio(scanner, total);

            System.out.println("\nO que deseja fazer?");
            System.out.println("1 - Voltar ao menu dos relatórios");
            System.out.println("2 - Cadastrar novo cliente");
            System.out.println("3 - Sair do programa");
            opcao = lerOpcao(scanner, "\nEscolha uma opção (1 a 3): ", 1, 3);
        } 

        System.out.println("\nPrograma encerrado. Obrigado!");
     }
     
    // Subprogramas
    static void escolherRelatorio(Scanner scanner, int total) {
        imprimirMenu("\nQual relatório deseja ver?", RELATORIOS);
        int relatorio = lerOpcao(scanner, "Escolha uma opção (1 ou 2): ", 1, 2);

        if (relatorio == 1) {
            imprimirRelatorio("Relatório Geral - Todos os Atendimentos", 0, total);
        } else {
           int[] contagemTipos = contarOcorrencias(tipos, 0, total, TIPOS_VEICULO.length);
            imprimirMenuComQuantidade("Tipo do veículo:", TIPOS_VEICULO, contagemTipos);
            int tipoFiltro = lerOpcao(scanner, "Escolha o tipo (1 a 3): ", 1, 3);
            imprimirRelatorioPorTipo(tipoFiltro, 0, total);
        }
    }

    static void imprimirRelatorioPorTipo(int tipoFiltro, int inicio, int fim) {
        System.out.println("\nRelatório por Tipo de veículo: " + TIPOS_VEICULO[tipoFiltro - 1]);
        int quantidade = 0;
        double soma = 0;
        for (int i = inicio; i < fim; i++) {
            if (tipos[i] == tipoFiltro) {
                quantidade++;
                soma += valores[i];
                System.out.printf("%d) %s | %s | R$ %.2f%n",
                        quantidade, nomes[i], SERVICOS[servicos[i] - 1], valores[i]);
            }
        }
        if (quantidade == 0) {
            System.out.println("Nenhum atendimento para este tipo de veículo.");
        } else {
            System.out.println("\nQuantidade de atendimentos: " + quantidade);
            System.out.printf("Valor total deste tipo: R$ %.2f%n", soma);
        }
    }

    static double calcularValor(int tipo, int servico) {
        return TABELA_PRECOS[tipo - 1][servico - 1];
    }
    static void imprimirMenu(String titulo, String[] opcoes) {
        System.out.println("\n" + titulo);
        for (int i = 0; i < opcoes.length; i++) {
            System.out.println((i + 1) + " - " + opcoes[i]);
        }
    }

    static void imprimirRelatorioCliente(String nome, int inicio, int fim) {
        System.out.println("\n- RELATÓRIO DO ATENDIMENTO - " + nome);
        for (int i = inicio; i < fim; i++) {
            System.out.printf("%d) %s | %s | R$ %.2f%n",
                    i - inicio + 1, TIPOS_VEICULO[tipos[i] - 1], SERVICOS[servicos[i] - 1], valores[i]);
        }
        System.out.printf("Total a pagar: R$ %.2f%n", somarValores(inicio, fim));
    }

    static void imprimirMenuComQuantidade(String titulo, String[] opcoes, int[] contagem) {
        System.out.println("\n" + titulo);
        for (int i = 0; i < opcoes.length; i++) {
            System.out.println((i + 1) + " - " + opcoes[i] + " - " + contagem[i] + " atendimento(s)");
        }
    }

    static void imprimirRelatorio(String titulo, int inicio, int fim) {
        int quantidade = fim - inicio;
        System.out.println("  " + titulo);

        int clientes = numeroCliente[fim - 1] - numeroCliente[inicio] + 1;
        System.out.println("Quantidade de clientes: " + clientes);
        System.out.println("Quantidade de atendimentos: " + quantidade);

        imprimirRelacao(inicio, fim);
        imprimirTotalPorCliente(inicio, fim);

        int[] contagemTipos = contarOcorrencias(tipos, inicio, fim, TIPOS_VEICULO.length);
        int[] contagemServicos = contarOcorrencias(servicos, inicio, fim, SERVICOS.length);

        imprimirPercentuais("Percentual de atendimentos por tipo de veículo:",
                TIPOS_VEICULO, contagemTipos, quantidade);
        imprimirPercentuais("Percentual de atendimentos por serviço:",
                SERVICOS, contagemServicos, quantidade);

        imprimirMaisAtendidos("Tipo(s) de veículo mais atendido(s):", TIPOS_VEICULO, contagemTipos);
        imprimirMaisAtendidos("Serviço(s) mais atendido(s):", SERVICOS, contagemServicos);

        System.out.printf("%nValor total arrecadado: R$ %.2f%n", somarValores(inicio, fim));
    }

    static void imprimirRelacao(int inicio, int fim) {
        System.out.println("\nRelação dos clientes");
        for (int i = inicio; i < fim; i++) {
            System.out.printf("%d) %s | %s | %s | R$ %.2f%n",
                    i - inicio + 1, nomes[i], TIPOS_VEICULO[tipos[i] - 1],
                    SERVICOS[servicos[i] - 1], valores[i]);
        }
    }

    static void imprimirTotalPorCliente(int inicio, int fim) {
        System.out.println("\nTotal por cliente");
        int i = inicio;
        while (i < fim) {
            int atual = numeroCliente[i];
            int quantidade = 0;
            double soma = 0;
            while (i < fim && numeroCliente[i] == atual) {
                quantidade++;
                soma += valores[i];
                i++;
            }
            System.out.printf("- %s: %d atendimento(s), R$ %.2f%n", nomes[i - 1], quantidade, soma);
        }
    }


    static int[] contarOcorrencias(int[] dados, int inicio, int fim, int tamanho) {
        int[] contagem = new int[tamanho];
        for (int i = inicio; i < fim; i++) {
            contagem[dados[i] - 1]++;
        }
        return contagem;
    }

    static double somarValores(int inicio, int fim) {
        double soma = 0;
        for (int i = inicio; i < fim; i++) {
            soma += valores[i];
        }
        return soma;
    }

    static void imprimirPercentuais(String titulo, String[] descricoes, int[] contagem, int total) {
        System.out.println("\n" + titulo);
        for (int i = 0; i < descricoes.length; i++) {
            double percentual = contagem[i] * 100.0 / total;
            System.out.printf("- %s: %d atendimento(s) (%.1f%%)%n", descricoes[i], contagem[i], percentual);
        }
    }

    static void imprimirMaisAtendidos(String titulo, String[] descricoes, int[] contagem) {
        int maior = contagem[0];
        for (int i = 1; i < contagem.length; i++) {
            if (contagem[i] > maior) {
                maior = contagem[i];
            }
        }
        System.out.println("\n" + titulo);
        for (int i = 0; i < contagem.length; i++) {
            if (contagem[i] == maior) {
                System.out.println("- " + descricoes[i] + " (" + maior + " atendimento(s))");
            }
        }
    }

    static String lerNome(Scanner scanner) {
        String nome;
        do {
            System.out.print("Nome do cliente: ");
            nome = scanner.nextLine().trim();
            if (nome.isEmpty()) {
                System.out.println("O nome não pode ficar vazio.");
            }
        } while (nome.isEmpty());
        return nome;
    }

    static int lerOpcao(Scanner scanner, String mensagem, int minimo, int maximo) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            try {
                int valor = Integer.parseInt(entrada);
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
                System.out.println("Opção inválida. Digite um valor entre " + minimo + " e " + maximo + ".");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }
}