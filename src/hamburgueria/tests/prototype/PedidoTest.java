package hamburgueria.tests.prototype;

import hamburgueria.prototype.EnderecoEntrega;
import hamburgueria.prototype.Pedido;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PedidoTest {

    @Test
    void deveClonarPedido()
            throws CloneNotSupportedException {

        Pedido pedido =
                new Pedido(
                        1,
                        "Arthur",
                        new EnderecoEntrega(
                                "Rua Luis Detzi",
                                53
                        )
                );

        Pedido clone =
                pedido.clone();

        assertEquals(
                pedido.getCliente(),
                clone.getCliente()
        );
    }
}