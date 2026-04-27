package restauranterevisaooo;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Restaurante - gerenciador central, agregação com Pedidos e Produtos.
 */
public class Restaurante {
    private List<Produto> cardapio;
    private List<Pedido> pedidos;

    public Restaurante() {
        this.cardapio = new ArrayList<>();
        this.pedidos = new ArrayList<>();
        inicializarCardapio();
    }

    private void inicializarCardapio() {
        // Factory pattern example
        cardapio.add(new Bebida("Coca-Cola", 5.0, "Refrigerante"));
        cardapio.add(new PratoPrincipal("Risoto de Java", 25.0, "Arroz, queijo, legumes"));
        cardapio.add(new Sobremesa("Torta de Limão", 10.0, true));
        cardapio.add(new Bebida("Suco de Melancia", 7.0, "Suco"));
    }

    public void adicionarPedido(Pedido pedido) {
        pedidos.add(pedido);
    }

    public void exibirCardapio() {
        System.out.println("=== CARDÁPIO ===");
        for (Produto p : cardapio) {
            p.exibirDetalhes();
        }
    }

    public void exibirPedidos() {
        System.out.println("=== PEDIDOS ===");
        for (Pedido p : pedidos) {
            System.out.println(p);
        }
    }

    public Produto buscarProdutoPorNome(String nome) {
        return cardapio.stream().filter(p -> p.getNome().equalsIgnoreCase(nome)).findFirst().orElse(null);
    }

    public List<Produto> getCardapio() {
        return cardapio;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }
}