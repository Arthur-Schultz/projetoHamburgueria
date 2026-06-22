package hamburgueria.tests.sistema;

import hamburgueria.sistema.PedidoStatusSistema;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PedidoStatusSistemaTest {

    @Test
    void devePrepararPedido() {
        assertEquals(
                "Preparando",
                new PedidoStatusSistema()
                        .prepararPedido()
        );
    }

    @Test
    void deveFinalizarPedido() {
        assertEquals(
                "Pronto",
                new PedidoStatusSistema()
                        .finalizarPedido()
        );
    }
}