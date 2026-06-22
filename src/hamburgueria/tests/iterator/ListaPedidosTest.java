package hamburgueria.tests.iterator;

import hamburgueria.iterator.ContadorPedidos;
import hamburgueria.iterator.ListaPedidos;
import hamburgueria.iterator.Pedido;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ListaPedidosTest {

    @Test
    void deveContarPedidos() {

        assertEquals(
                3,
                ContadorPedidos.contarPedidos(
                        new ListaPedidos(
                                new Pedido("X-Bacon"),
                                new Pedido("X-Tudo"),
                                new Pedido("X-Salada")
                        )
                )
        );
    }
}