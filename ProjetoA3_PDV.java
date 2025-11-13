import java.util.ArrayList;
import java.util.Scanner;

public class ProjetoA3_PDV {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int MAX_PRODUTOS = 100;
        int[] prodCod = new int[MAX_PRODUTOS];
        String[] prodNome = new String[MAX_PRODUTOS];
        double[] prodValor = new double[MAX_PRODUTOS];
        int[] prodEstoque = new int[MAX_PRODUTOS];
        int qtdProd = 0;

        final int MAX_CLIENTES = 100;
        int[] cliCod = new int[MAX_CLIENTES];
        String[] cliNome = new String[MAX_CLIENTES];
        int qtdCli = 0;

        final int MAX_VENDEDORES = 100;
        int[] vendCod = new int[MAX_VENDEDORES];
        String[] vendNome = new String[MAX_VENDEDORES];
        int qtdVend = 0;

        final int MAX_VENDAS = 9999;

        ArrayList<Integer[]> vendasItemProd = new ArrayList<>();
        ArrayList<Integer[]> vendasItemQtd = new ArrayList<>();
        ArrayList<Integer> vendasQtdItens = new ArrayList<>();
        ArrayList<Integer> vendasCli = new ArrayList<>();
        ArrayList<Integer> vendasVend = new ArrayList<>();
        ArrayList<Double> vendasTot = new ArrayList<>();
        ArrayList<String> vendasData = new ArrayList<>();
        ArrayList<String> vendasHora = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n==== PDV ====");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Cadastrar Cliente");
            System.out.println("3 - Cadastrar Vendedor");
            System.out.println("4 - Realizar Venda");
            System.out.println("5 - Relatório de Vendas");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    if (qtdProd < MAX_PRODUTOS) {
                        System.out.print("Código: ");
                        prodCod[qtdProd] = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Nome: ");
                        prodNome[qtdProd] = sc.nextLine();
                        System.out.print("Valor: ");
                        prodValor[qtdProd] = sc.nextDouble();
                        System.out.print("Estoque: ");
                        prodEstoque[qtdProd] = sc.nextInt();
                        sc.nextLine();
                        qtdProd++;
                        System.out.println("Produto cadastrado!");
                    } else {
                        System.out.println("Limite de produtos atingido.");
                    }
                    break;
                case 2:
                    if (qtdCli < MAX_CLIENTES) {
                        System.out.print("Código: ");
                        cliCod[qtdCli] = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Nome: ");
                        cliNome[qtdCli] = sc.nextLine();
                        qtdCli++;
                        System.out.println("Cliente cadastrado!");
                    } else {
                        System.out.println("Limite de clientes atingido.");
                    }
                    break;
                case 3:
                    if (qtdVend < MAX_VENDEDORES) {
                        System.out.print("Código: ");
                        vendCod[qtdVend] = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Nome: ");
                        vendNome[qtdVend] = sc.nextLine();
                        qtdVend++;
                        System.out.println("Vendedor cadastrado!");
                    } else {
                        System.out.println("Limite de vendedores atingido.");
                    }
                    break;
                case 4:
                    if (vendasTot.size() >= MAX_VENDAS) {
                        System.out.println("Limite de vendas atingido.");
                        break;
                    }
                    System.out.print("Digite o Código do cliente: ");
                    int idCli = sc.nextInt();
                    int locCli = buscarIndice(cliCod, qtdCli, idCli);
                    if (locCli == -1) {
                        System.out.println("Cliente não encontrado.");
                        break;
                    }
                    System.out.print("Digite o Código do vendedor: ");
                    int idVend = sc.nextInt();
                    int locVend = buscarIndice(vendCod, qtdVend, idVend);
                    if (locVend == -1) {
                        System.out.println("Vendedor não encontrado.");
                        break;
                    }

                    ArrayList<Integer> itensVendaProd = new ArrayList<>();
                    ArrayList<Integer> itensVendaQtd = new ArrayList<>();
                    double totalVenda = 0.0;

                    while (true) {
                        System.out.print("Código do produto (0 para finalizar): ");
                        int cProd = sc.nextInt();
                        if (cProd == 0) break;

                        int idxProd = buscarIndice(prodCod, qtdProd, cProd);
                        if (idxProd == -1) {
                            System.out.println("Produto não encontrado.");
                        } else {
                            System.out.print("Quantidade: ");
                            int qtd = sc.nextInt();
                            if (prodEstoque[idxProd] < qtd) {
                                System.out.println("Estoque insuficiente!");
                            } else {
                                itensVendaProd.add(idxProd);
                                itensVendaQtd.add(qtd);
                                prodEstoque[idxProd] -= qtd;
                                totalVenda += prodValor[idxProd] * qtd;
                            }
                        }
                    }

                    if (itensVendaProd.isEmpty()) {
                        System.out.println("Venda cancelada (nenhum produto).");
                    } else {
                        vendasItemProd.add(itensVendaProd.toArray(new Integer[0]));
                        vendasItemQtd.add(itensVendaQtd.toArray(new Integer[0]));
                        vendasQtdItens.add(itensVendaProd.size());
                        vendasCli.add(locCli);
                        vendasVend.add(locVend);
                        vendasTot.add(totalVenda);

                        String data = java.time.LocalDate.now().toString();
                        String hora = java.time.LocalTime.now().toString().substring(0, 5);
                        vendasData.add(data);
                        vendasHora.add(hora);

                        System.out.println("\n----- RECIBO -----");
                        System.out.println("Data: " + data + " - " + hora);
                        System.out.println("Cliente: " + cliNome[locCli]);
                        System.out.println("Vendedor: " + vendNome[locVend]);
                        for (int i = 0; i < itensVendaProd.size(); i++) {
                            int pIdx = itensVendaProd.get(i);
                            int qtdP = itensVendaQtd.get(i);
                            double valorP = prodValor[pIdx] * qtdP;
                            System.out.println(prodNome[pIdx] + " x" + qtdP + " = R$ " + String.format("%.2f", valorP));
                        }
                        System.out.println("Total: R$ " + String.format("%.2f", totalVenda));
                        
                        // Cálculo da comissão e imposto da venda atual
                        double comissao = totalVenda * 0.05;
                        double imposto = totalVenda * 0.25;
                        System.out.println("Comissão do vendedor (5%): R$ " + String.format("%.2f", comissao));
                        System.out.println("Imposto sobre a venda (25%): R$ " + String.format("%.2f", imposto));
                    }
                    break;
                case 5:
                    System.out.print("Data inicial (yyyy-MM-dd): ");
                    String dataIni = sc.nextLine();
                    System.out.print("Data final   (yyyy-MM-dd): ");
                    String dataFim = sc.nextLine();

                    int[] prodVendidos = new int[MAX_PRODUTOS];
                    double totalPeriodo = 0.0;
                    double[] comissaoVend = new double[MAX_VENDEDORES];

                    for (int i = 0; i < vendasTot.size(); i++) {
                        String dataVenda = vendasData.get(i);
                        if (dataVenda.compareTo(dataIni) >= 0 && dataVenda.compareTo(dataFim) <= 0) {
                            totalPeriodo += vendasTot.get(i);

                            int idxV = vendasVend.get(i);
                            comissaoVend[idxV] += vendasTot.get(i) * 0.05;

                            Integer[] arrP = vendasItemProd.get(i);
                            Integer[] arrQ = vendasItemQtd.get(i);

                            for (int j = 0; j < arrP.length; j++) {
                                int idxP = arrP[j];
                                prodVendidos[idxP] += arrQ[j];
                            }
                        }
                    }

                    double impostoTotal = totalPeriodo * 0.25;

                    System.out.println("\n--- RELATÓRIO ---");
                    System.out.println("Produtos vendidos:");
                    for (int i = 0; i < qtdProd; i++) {
                        if (prodVendidos[i] > 0) {
                            System.out.println(prodNome[i] + ": " + prodVendidos[i]);
                        }
                    }

                    System.out.println("Total de vendas no período: R$ " + String.format("%.2f", totalPeriodo));
                    System.out.println("Imposto (25%): R$ " + String.format("%.2f", impostoTotal));
                    System.out.println("Comissão dos vendedores:");
                    for (int i = 0; i < qtdVend; i++) {
                        if (comissaoVend[i] > 0) {
                            System.out.println(vendNome[i] + ": R$ " + String.format("%.2f", comissaoVend[i]));
                        }
                    }
                    break;
                case 0:
                    System.out.println("Sistema finalizado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        sc.close();
    }

    private static int buscarIndice(int[] array, int tamanho, int valor) {
        for (int i = 0; i < tamanho; i++) {
            if (array[i] == valor) return i;
        }
        return -1;
    }
}
