package restauranterevisaooo;

import java.util.Scanner;

/**
 * Classe principal RestauranteMain - interface do usuário.
 */
public class RestauranteMain {
    private static Restaurante restaurante = new Restaurante();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        exibirIntroducao();
        menuPrincipal();
    }

    private static void exibirIntroducao() {
        System.out.println("=== SISTEMA RESTAURANTE - REVISÃO OOP ===");
        System.out.println("Bem-vindo ao restaurante! Este programa demonstra conceitos de OOP em Java.");
    }

    private static void menuPrincipal() {
        while (true) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Exibir Cardápio");
            System.out.println("2. Criar Novo Pedido");
            System.out.println("3. Exibir Pedidos");
            System.out.println("4. Demonstração de Conceitos");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (opcao) {
                case 1:
                    restaurante.exibirCardapio();
                    break;
                case 2:
                    criarNovoPedido();
                    break;
                case 3:
                    restaurante.exibirPedidos();
                    break;
                case 4:
                    demonstracaoConceitos();
                    break;
                case 5:
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private static void criarNovoPedido() {
        System.out.print("Nome do cliente: ");
        String nome = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        Cliente cliente = new Cliente(nome, telefone);

        System.out.println("Tipo de pedido: 1. Local  2. Delivery");
        int tipo = scanner.nextInt();
        scanner.nextLine();

        Pedido pedido;
        if (tipo == 2) {
            System.out.print("Endereço de entrega: ");
            String endereco = scanner.nextLine();
            pedido = new Delivery(cliente, endereco);
        } else {
            pedido = new Pedido(cliente);
        }

        adicionarItensAoPedido(pedido);

        System.out.println("Método de pagamento: 1. Cartão  2. Pix");
        int metodo = scanner.nextInt();
        scanner.nextLine();

        MetodoPagamento pagamento;
        if (metodo == 1) {
            System.out.print("Número do cartão: ");
            String cartao = scanner.nextLine();
            pagamento = new PagamentoCartao(cartao);
        } else {
            System.out.print("Chave Pix: ");
            String pix = scanner.nextLine();
            pagamento = new PagamentoPix(pix);
        }

        try {
            pedido.finalizarPedido(pagamento);
            restaurante.adicionarPedido(pedido);
            System.out.println("Pedido criado com sucesso!");
        } catch (RestauranteException e) {
            System.out.println("Erro ao finalizar pedido: " + e.getMessage());
        }
    }

    private static void adicionarItensAoPedido(Pedido pedido) {
        while (true) {
            restaurante.exibirCardapio();
            System.out.print("Nome do produto (ou 'fim' para terminar): ");
            String nomeProduto = scanner.nextLine();
            if (nomeProduto.equalsIgnoreCase("fim")) break;

            Produto produto = restaurante.buscarProdutoPorNome(nomeProduto);
            if (produto == null) {
                System.out.println("Produto não encontrado!");
                continue;
            }

            System.out.print("Quantidade: ");
            int quantidade = scanner.nextInt();
            scanner.nextLine();

            ItemPedido item = new ItemPedido(produto, quantidade);
            pedido.adicionarItem(item);
            System.out.println("Item adicionado!");
        }
    }

    private static void demonstracaoConceitos() {
        System.out.println("=== DEMONSTRAÇÃO DE CONCEITOS ===");
        demonstracao1_ClassesObjetos();
        demonstracao2_Encapsulamento();
        demonstracao3_Heranca();
        demonstracao4_Polimorfismo();
        demonstracao5_Interface();
        demonstracao6_Enum();
        demonstracao7_Associacao();
        demonstracao8_Agregacao();
        demonstracao9_Composicao();
    }

    private static void demonstracao1_ClassesObjetos() {
        System.out.println("1. Classes e Objetos:");
        Cliente cliente = new Cliente("João", "11999999999");
        System.out.println("Cliente criado: " + cliente);
    }

    private static void demonstracao2_Encapsulamento() {
        System.out.println("2. Encapsulamento:");
        Produto produto = new Bebida("Coca", 5.0, "Refrigerante");
        System.out.println("Nome: " + produto.getNome() + ", Preço: " + produto.getPreco());
    }

    private static void demonstracao3_Heranca() {
        System.out.println("3. Herança:");
        Bebida bebida = new Bebida("Suco", 7.0, "Natural");
        bebida.exibirDetalhes();
    }

    private static void demonstracao4_Polimorfismo() {
        System.out.println("4. Polimorfismo:");
        Produto p1 = new Bebida("Refrigerante", 5.0, "Cola");
        Produto p2 = new PratoPrincipal("Risoto", 25.0, "Arroz");
        p1.exibirDetalhes();
        p2.exibirDetalhes();
    }

    private static void demonstracao5_Interface() {
        System.out.println("5. Interface:");
        MetodoPagamento cartao = new PagamentoCartao("1234-5678");
        cartao.processarPagamento(10.0, () -> System.out.println("Callback executado"));
    }

    private static void demonstracao6_Enum() {
        System.out.println("6. Enum:");
        StatusPedido status = StatusPedido.PENDENTE;
        System.out.println("Status: " + status);
    }

    private static void demonstracao7_Associacao() {
        System.out.println("7. Associação:");
        Cliente c = new Cliente("Maria", "11888888888");
        Pedido p = new Pedido(c);
        System.out.println("Pedido associado a cliente: " + p.getCliente().getNome());
    }

    private static void demonstracao8_Agregacao() {
        System.out.println("8. Agregação:");
        Pedido pedido = new Pedido(new Cliente("Ana", "11777777777"));
        pedido.adicionarItem(new ItemPedido(new Bebida("Água", 3.0, "Mineral"), 2));
        System.out.println("Total: " + pedido.calcularTotal());
    }

    private static void demonstracao9_Composicao() {
        System.out.println("9. Composição:");
        ItemPedido item = new ItemPedido(new Sobremesa("Sorvete", 8.0, true), 1);
        System.out.println("Item: " + item);
    }
}