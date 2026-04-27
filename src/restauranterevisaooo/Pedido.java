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

    public void finalizarPedido(MetodoPagamento metodo) throws RestauranteException {
        this.metodoPagamento = metodo;
        // Polimorfismo: lambda e classe anônima
        metodo.processarPagamento(calcularTotal(), () -> {
            System.out.println("Pagamento processado com sucesso via " + metodo.getClass().getSimpleName());
        });

        // Iniciar thread para preparo
        new Thread(() -> {
            try {
                status = StatusPedido.EM_PREPARO;
                System.out.println("Iniciando preparo do pedido...");
                Thread.sleep(3000); // Simula tempo de preparo
                status = StatusPedido.PRONTO;
                System.out.println("Pedido pronto!");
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