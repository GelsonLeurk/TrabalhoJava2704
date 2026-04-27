package restauranterevisaooo;

/**
 * Classe Delivery - herda de Pedido.
 */
public class Delivery extends Pedido {
    private String enderecoEntrega;

    public Delivery(Cliente cliente, String enderecoEntrega) {
        super(cliente);
        this.enderecoEntrega = enderecoEntrega;
    }

    public String getEnderecoEntrega() {
        return enderecoEntrega;
    }

    @Override
    public String toString() {
        return super.toString() + " - Entrega: " + enderecoEntrega;
    }
}