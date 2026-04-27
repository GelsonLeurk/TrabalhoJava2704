package restauranterevisaooo;

/**
 * Classe PratoPrincipal - herda de Produto.
 */
public class PratoPrincipal extends Produto {
    private String ingredientes;

    public PratoPrincipal(String nome, double preco, String ingredientes) {
        super(nome, preco);
        this.ingredientes = ingredientes;
    }

    public String getIngredientes() {
        return ingredientes;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Prato Principal: " + getNome() + " - Ingredientes: " + ingredientes + " - Preço: R$ " + getPreco());
    }
}