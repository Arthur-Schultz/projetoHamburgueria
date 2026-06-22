package hamburgueria.tests.memento;

import hamburgueria.memento.Pedido;
import hamburgueria.memento.PedidoPreparando;
import hamburgueria.memento.PedidoPronto;
import hamburgueria.memento.PedidoRecebido;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PedidoTest {

    @Test
    void deveRestaurarEstadoRecebido() {

        Pedido pedido = new Pedido();

        pedido.setEstado(
                PedidoRecebido.getInstance()
        );

        pedido.setEstado(
                PedidoPreparando.getInstance()
        );

        pedido.setEstado(
                PedidoPronto.getInstance()
        );

        pedido.restaurarEstado(0);

        assertEquals(
                "Recebido",
                pedido.getEstado()
                        .getNomeEstado()
        );
    }

    @Test
    void deveRestaurarEstadoPreparando() {

        Pedido pedido = new Pedido();

        pedido.setEstado(
                PedidoRecebido.getInstance()
        );

        pedido.setEstado(
                PedidoPreparando.getInstance()
        );

        pedido.setEstado(
                PedidoPronto.getInstance()
        );

        pedido.restaurarEstado(1);

        assertEquals(
                "Preparando",
                pedido.getEstado()
                        .getNomeEstado()
        );
    }
}