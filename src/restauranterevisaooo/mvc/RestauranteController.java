package restauranterevisaooo.mvc;

import restauranterevisaooo.*;

public class RestauranteController {
    private final Restaurante restaurante;
    private final RestauranteView view;

    public RestauranteController(Restaurante restaurante, RestauranteView view) {
        this.restaurante = restaurante;
        this.view = view;
    }

    public void iniciar() {
        view.mostrarIntroducao();
        while (true) {
            view.mostrarMenu();
            int opcao = view.lerOpcao();
            switch (opcao) {
                case 1:
                    view.mostrarCardapio(restaurante.getCardapio());
                    break;
                case 2:
                    criarNovoPedido();
                    break;
                case 3:
                    view.mostrarPedidos(restaurante.getPedidos());
                    break;
                case 4:
                    demonstracaoConceitos();
                    break;
                case 5:
                    view.mostrarMensagem("Saindo...");
                    return;
                default:
                    view.mostrarMensagem("Opção inválida!");
            }
        }
    }

    private void criarNovoPedido() {
        String nome = view.lerTexto("Nome do cliente: ");
        String telefone = view.lerTexto("Telefone: ");
        Cliente cliente = new Cliente(nome, telefone);

        int tipo = view.lerInteiro("Tipo de pedido: 1. Local  2. Delivery\n");
        Pedido pedido;
        if (tipo == 2) {
            String endereco = view.lerTexto("Endereço de entrega: ");
            pedido = new Delivery(cliente, endereco);
        } else {
            pedido = new Pedido(cliente);
        }

        adicionarItensAoPedido(pedido);

        int metodo = view.lerInteiro("Método de pagamento: 1. Cartão  2. Pix\n");
        MetodoPagamento pagamento;
        if (metodo == 1) {
            String cartao = view.lerTexto("Número do cartão: ");
            pagamento = new PagamentoCartao(cartao);
        } else {
            String pix = view.lerTexto("Chave Pix: ");
            pagamento = new PagamentoPix(pix);
        }

        try {
            pedido.finalizarPedido(pagamento, () -> view.mostrarMensagem("Pagamento processado com sucesso via " + pagamento.getClass().getSimpleName()));
            restaurante.adicionarPedido(pedido);
            view.mostrarMensagem("Pedido criado com sucesso!");
        } catch (RestauranteException e) {
            view.mostrarMensagem("Erro ao finalizar pedido: " + e.getMessage());
        }
    }

    private void adicionarItensAoPedido(Pedido pedido) {
        while (true) {
            view.mostrarCardapio(restaurante.getCardapio());
            String nomeProduto = view.lerTexto("Nome do produto (ou 'fim' para terminar): ");
            if (nomeProduto.equalsIgnoreCase("fim")) {
                break;
            }

            Produto produto = restaurante.buscarProdutoPorNome(nomeProduto);
            if (produto == null) {
                view.mostrarMensagem("Produto não encontrado!");
                continue;
            }

            int quantidade = view.lerInteiro("Quantidade: ");
            ItemPedido item = new ItemPedido(produto, quantidade);
            pedido.adicionarItem(item);
            view.mostrarMensagem("Item adicionado!");
        }
    }

    private void demonstracaoConceitos() {
        view.mostrarMensagem("=== DEMONSTRAÇÃO DE CONCEITOS ===");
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

    private void demonstracao1_ClassesObjetos() {
        view.mostrarMensagem("1. Classes e Objetos:");
        Cliente cliente = new Cliente("João", "11999999999");
        view.mostrarMensagem("Cliente criado: " + cliente);
    }

    private void demonstracao2_Encapsulamento() {
        view.mostrarMensagem("2. Encapsulamento:");
        Produto produto = new Bebida("Coca", 5.0, "Refrigerante");
        view.mostrarMensagem("Nome: " + produto.getNome() + ", Preço: " + produto.getPreco());
    }

    private void demonstracao3_Heranca() {
        view.mostrarMensagem("3. Herança:");
        Bebida bebida = new Bebida("Suco", 7.0, "Natural");
        bebida.exibirDetalhes();
    }

    private void demonstracao4_Polimorfismo() {
        view.mostrarMensagem("4. Polimorfismo:");
        Produto p1 = new Bebida("Refrigerante", 5.0, "Cola");
        Produto p2 = new PratoPrincipal("Risoto", 25.0, "Arroz");
        p1.exibirDetalhes();
        p2.exibirDetalhes();
    }

    private void demonstracao5_Interface() {
        view.mostrarMensagem("5. Interface:");
        MetodoPagamento cartao = new PagamentoCartao("1234-5678");
        cartao.processarPagamento(10.0, () -> view.mostrarMensagem("Callback executado"));
    }

    private void demonstracao6_Enum() {
        view.mostrarMensagem("6. Enum:");
        StatusPedido status = StatusPedido.PENDENTE;
        view.mostrarMensagem("Status: " + status);
    }

    private void demonstracao7_Associacao() {
        view.mostrarMensagem("7. Associação:");
        Cliente c = new Cliente("Maria", "11888888888");
        Pedido p = new Pedido(c);
        view.mostrarMensagem("Pedido associado a cliente: " + p.getCliente().getNome());
    }

    private void demonstracao8_Agregacao() {
        view.mostrarMensagem("8. Agregação:");
        Pedido pedido = new Pedido(new Cliente("Ana", "11777777777"));
        pedido.adicionarItem(new ItemPedido(new Bebida("Água", 3.0, "Mineral"), 2));
        view.mostrarMensagem("Total: " + pedido.calcularTotal());
    }

    private void demonstracao9_Composicao() {
        view.mostrarMensagem("9. Composição:");
        ItemPedido item = new ItemPedido(new Sobremesa("Sorvete", 8.0, true), 1);
        view.mostrarMensagem("Item: " + item);
    }
}