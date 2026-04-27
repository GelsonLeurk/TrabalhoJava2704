package restauranterevisaooo;

/**
 * Interface MetodoPagamento - contrato para polimorfismo.
 */
@FunctionalInterface
public interface MetodoPagamento {
    void processarPagamento(double valor, Runnable callback);
}