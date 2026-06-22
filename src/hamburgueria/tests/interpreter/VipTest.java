package hamburgueria.tests.interpreter;

import hamburgueria.interpreter.Contexto;
import hamburgueria.interpreter.Vip;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class VipTest {

    @Test
    void deveReconhecerVip() {

        assertTrue(
                new Vip().interpretar(
                        new Contexto("VIP")
                )
        );
    }
}