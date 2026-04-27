package restauranterevisaooo;

/**
 * Exceção customizada para o restaurante.
 */
public class RestauranteException extends Exception {
    public RestauranteException(String message) {
        super(message);
    }

    public RestauranteException(String message, Throwable cause) {
        super(message, cause);
    }
}