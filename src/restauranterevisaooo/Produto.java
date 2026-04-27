package restauranterevisaooo;

/**
 * Classe abstrata Produto - representa um item genérico do cardápio.
 * Não podemos instanciar um "Produto" diretamente, apenas subclasses específicas.
 */
public abstract class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    // Método abstrato que deve ser implementado pelas subclasses
    public abstract void exibirDetalhes();
}