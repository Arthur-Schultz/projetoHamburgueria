package hamburgueria.tests.visitor;

import hamburgueria.visitor.Cliente;
import hamburgueria.visitor.RelatorioVisitor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClienteTest {

    @Test
    void deveExibirCliente() {

        assertEquals(
                "Cliente: Arthur",
                new Cliente("Arthur")
                        .aceitar(
                                new RelatorioVisitor()
                        )
        );
    }
}