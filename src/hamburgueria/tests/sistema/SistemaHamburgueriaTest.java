package hamburgueria.tests.sistema;

import hamburgueria.sistema.SistemaHamburgueria;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

public class SistemaHamburgueriaTest {

    @Test
    void deveRetornarMesmaInstancia() {
        assertSame(
                SistemaHamburgueria.getInstancia(),
                SistemaHamburgueria.getInstancia()
        );
    }
}