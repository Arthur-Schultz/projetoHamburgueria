package hamburgueria.tests.proxy;

import hamburgueria.proxy.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PedidoProxyTest {

    @Test
    void deveRetornarDadosCliente() {

        BD.addPedido(
                new Pedido(
                        1,
                        "Arthur",
                        "Rua Luiz Detzi",
                        50.0f,
                        20.0f
                )
        );

        assertEquals(
                "Arthur",
                new PedidoProxy(1)
                        .obterDadosCliente()
                        .get(0)
        );
    }

    @Test
    void deveRetornarValorVenda() {

        BD.addPedido(
                new Pedido(
                        2,
                        "Pedro",
                        "Rua Halfeld",
                        60.0f,
                        25.0f
                )
        );

        assertEquals(
                60.0f,
                new PedidoProxy(2)
                        .obterDadosFinanceiros(
                                new Funcionario(
                                        "Gerente",
                                        true
                                )
                        )
                        .get(0)
        );
    }
}