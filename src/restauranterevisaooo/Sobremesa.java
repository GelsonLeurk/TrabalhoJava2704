package restauranterevisaooo;

/**
 * Classe Sobremesa - herda de Produto.
 */
public class Sobremesa extends Produto {
    private boolean vegana;

    public Sobremesa(String nome, double preco, boolean vegana) {
        super(nome, preco);
        this.vegana = vegana;
    }

    public boolean isVegana() {
        return vegana;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Sobremesa: " + getNome() + " - Vegana: " + (vegana ? "Sim" : "Não") + " - Preço: R$ " + getPreco());
    }
}