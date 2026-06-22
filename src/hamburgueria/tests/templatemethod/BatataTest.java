package hamburgueria.tests.templatemethod;

import hamburgueria.templatemethod.Batata;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BatataTest {

    @Test
    void devePrepararBatata() {

        assertEquals(
                "Batata preparada - Batata embalada",
                new Batata().preparar()
        );
    }
}