package hamburgueria.tests.state;

import hamburgueria.state.Pedido;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PedidoTest {

    @Test
    void deveIniciarRecebido() {

        assertEquals(
                "Recebido",
                new Pedido().getEstado()
        );
    }

    @Test
    void deveIrParaPreparando() {

        Pedido pedido = new Pedido();

        pedido.preparar();

        assertEquals(
                "Preparando",
                pedido.getEstado()
        );
    }

    @Test
    void deveIrParaPronto() {

        Pedido pedido = new Pedido();

        pedido.preparar();
        pedido.finalizar();

        assertEquals(
                "Pronto",
                pedido.getEstado()
        );
    }
}