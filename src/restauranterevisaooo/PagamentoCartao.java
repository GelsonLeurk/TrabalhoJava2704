package restauranterevisaooo;

/**
 * Classe PagamentoCartao - implementa MetodoPagamento.
 */
public class PagamentoCartao implements MetodoPagamento {
    private String numeroCartao;

    public PagamentoCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    @Override
    public void processarPagamento(double valor, Runnable callback) {
        System.out.println("Processando pagamento de R$ " + valor + " via cartão " + numeroCartao);
        // Simula processamento
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        callback.run();
    }
}