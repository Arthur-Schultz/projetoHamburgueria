package hamburgueria.tests.sistema;

import hamburgueria.sistema.FluxoPedidoFacade;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FluxoPedidoFacadeTest {

    @Test
    void deveCriarPedidoCompleto() {
        assertEquals(
                "Arthur",
                new FluxoPedidoFacade()
                        .criarPedidoCompleto()
                        .getCliente()
        );
    }

    @Test
    void deveAplicarDescontoPix() {
        assertEquals(
                31.5f,
                new FluxoPedidoFacade()
                        .criarPedidoCompleto()
                        .getValorFinal()
        );
    }

    @Test
    void deveNotificarStatusPedido() {
        assertEquals(
                "Pronto",
                new FluxoPedidoFacade()
                        .criarPedidoCompleto()
                        .getStatus()
        );
    }
}