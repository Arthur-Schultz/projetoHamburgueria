package hamburgueria.proxy;

import java.util.HashMap;
import java.util.Map;

public class BD {

    private static Map<Integer, Pedido> pedidos =
            new HashMap<>();

    public static Pedido getPedido(
            Integer numero) {

        return pedidos.get(numero);
    }

    public static void addPedido(
            Pedido pedido) {

        pedidos.put(
                pedido.getNumero(),
                pedido
        );
    }
}