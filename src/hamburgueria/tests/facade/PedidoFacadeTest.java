package hamburgueria.tests.facade;

import hamburgueria.facade.PedidoFacade;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PedidoFacadeTest {

    @Test
    void deveFinalizarPedido() {

        assertTrue(
                new PedidoFacade()
                        .finalizarPedido()
        );
    }
}