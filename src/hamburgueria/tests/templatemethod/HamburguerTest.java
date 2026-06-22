package hamburgueria.tests.templatemethod;

import hamburgueria.templatemethod.Hamburguer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HamburguerTest {

    @Test
    void devePrepararHamburguer() {

        assertEquals(
                "Hamburguer montado - Hamburguer embalado",
                new Hamburguer().preparar()
        );
    }
}