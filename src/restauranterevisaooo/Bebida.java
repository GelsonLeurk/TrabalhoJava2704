package restauranterevisaooo;

/**
 * Classe Bebida - herda de Produto.
 */
public class Bebida extends Produto {
    private String tipo; // e.g., "Refrigerante", "Suco"

    public Bebida(String nome, double preco, String tipo) {
        super(nome, preco);
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Bebida: " + getNome() + " - Tipo: " + tipo + " - Preço: R$ " + getPreco());
    }
}