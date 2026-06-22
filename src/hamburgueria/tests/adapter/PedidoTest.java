package hamburgueria.tests.adapter;

import hamburgueria.adapter.Pedido;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PedidoTest {

    @Test
    void deveArmazenarPagamentoPix() {

        Pedido pedido = new Pedido();

        pedido.setPagamento("PIX");

        assertEquals(
                1,
                pedido.getCodigoPagamento()
        );
    }

    @Test
    void deveRecuperarPagamentoPix() {

        Pedido pedido = new Pedido();

        pedido.setPagamento("PIX");

        assertEquals(
                "PIX",
                pedido.getPagamento()
        );
    }
}