package hamburgueria.tests.builder;

import hamburgueria.builder.PedidoBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PedidoBuilderTest {

    @Test
    void deveRetornarNomeCliente() {

        assertEquals(
                "Arthur",
                new PedidoBuilder()
                        .setNumero(1)
                        .setCliente("Arthur")
                        .build()
                        .getCliente()
        );

    }
}