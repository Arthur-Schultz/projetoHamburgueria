package hamburgueria.tests.singleton;

import hamburgueria.singleton.Caixa;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

public class CaixaTest {

    @Test
    void deveRetornarMesmaInstancia() {

        Caixa caixa1 = Caixa.getInstancia();
        Caixa caixa2 = Caixa.getInstancia();

        assertSame(caixa1, caixa2);
    }
}