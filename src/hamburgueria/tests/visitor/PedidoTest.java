package hamburgueria.tests.visitor;

import hamburgueria.visitor.Pedido;
import hamburgueria.visitor.RelatorioVisitor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PedidoTest {

    @Test
    void deveExibirPedido() {

        assertEquals(
                "Pedido: 1",
                new Pedido(1)
                        .aceitar(
                                new RelatorioVisitor()
                        )
        );
    }
}