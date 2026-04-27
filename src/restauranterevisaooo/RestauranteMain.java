package restauranterevisaooo;

import restauranterevisaooo.mvc.RestauranteController;
import restauranterevisaooo.mvc.RestauranteView;

/**
 * Classe principal RestauranteMain - ponto de entrada do sistema.
 */
public class RestauranteMain {
    public static void main(String[] args) {
        Restaurante restaurante = new Restaurante();
        RestauranteView view = new RestauranteView();
        RestauranteController controller = new RestauranteController(restaurante, view);
        controller.iniciar();
    }
}
