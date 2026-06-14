import java.util.Scanner;

public class MarketplaceR01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CatalogoServicos catalogo = new CatalogoServicos();

        int opcao;

        do {
            System.out.println("\n===== MARKETPLACE - R01 =====");
            System.out.println("1 - Listar serviços");
            System.out.println("2 - Cadastrar serviço");
            System.out.println("3 - Buscar serviço");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    catalogo.listarServicos();
                    break;

                case 2:
                    System.out.print("Nome do serviço: ");
                    String nome = scanner.nextLine();

                    System.out.print("Descrição do serviço: ");
                    String descricao = scanner.nextLine();

                    System.out.print("Valor do serviço: ");
                    double valor = scanner.nextDouble();
                    scanner.nextLine();

                    catalogo.cadastrarServico(nome, descricao, valor);
                    break;

                case 3:
                    System.out.print("Digite o nome do serviço: ");
                    String nomeBusca = scanner.nextLine();

                    Servico servicoEncontrado = catalogo.buscarServicoPorNome(nomeBusca);

                    if (servicoEncontrado != null) {
                        System.out.println("Serviço encontrado:");
                        servicoEncontrado.exibirInformacoes();
                    } else {
                        System.out.println("Serviço não encontrado.");
                    }
                    break;

                case 4:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 4);

        scanner.close();
    }
}
