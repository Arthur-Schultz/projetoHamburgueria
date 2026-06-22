package hamburgueria.tests.observer;

import hamburgueria.observer.Cliente;
import hamburgueria.observer.Pedido;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClienteTest {

    @Test
    void deveReceberAtualizacaoPedido() {

        Cliente cliente = new Cliente();

        Pedido pedido = new Pedido();
        pedido.setObservador(cliente);
        pedido.setStatus("Preparando");

        assertEquals(
                "Preparando",
                cliente.getStatus()
        );
    }
}