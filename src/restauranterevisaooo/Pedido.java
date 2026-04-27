package restauranterevisaooo;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Pedido - agregação com List<ItemPedido>.
 * Contém threads para simular preparo.
 */
public class Pedido {
    protected Cliente cliente;
    protected List<ItemPedido> itens;
    protected StatusPedido status;
    protected MetodoPagamento metodoPagamento;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.status = StatusPedido.PENDENTE;
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    public double calcularTotal() {
        // Uso de Stream API
        return itens.stream().mapToDouble(ItemPedido::getSubtotal).sum();
    }

    public void finalizarPedido(MetodoPagamento metodo, Runnable pagamentoSucessoCallback) throws RestauranteException {
        this.metodoPagamento = metodo;
        metodo.processarPagamento(calcularTotal(), pagamentoSucessoCallback);

        new Thread(() -> {
            try {
                status = StatusPedido.EM_PREPARO;
                Thread.sleep(3000); // Simula tempo de preparo
                status = StatusPedido.PRONTO;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }

    public StatusPedido getStatus() {
        return status;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    @Override
    public String toString() {
        return "Pedido de " + cliente.getNome() + " - Total: R$ " + calcularTotal() + " - Status: " + status;
    }
}