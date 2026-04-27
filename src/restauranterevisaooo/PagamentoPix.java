package restauranterevisaooo;

/**
 * Classe PagamentoPix - implementa MetodoPagamento.
 */
public class PagamentoPix implements MetodoPagamento {
    private String chavePix;

    public PagamentoPix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void processarPagamento(double valor, Runnable callback) {
        System.out.println("Processando pagamento de R$ " + valor + " via Pix " + chavePix);
        // Simula processamento
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        callback.run();
    }
}