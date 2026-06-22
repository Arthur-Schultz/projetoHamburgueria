package hamburgueria.tests.bridge;

import hamburgueria.bridge.Gerente;
import hamburgueria.bridge.Senior;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GerenteTest {

    @Test
    void deveCalcularSalarioGerenteSenior() {

        Gerente gerente = new Gerente(1000f);
        gerente.setNivel(new Senior());

        assertEquals(
                2600f,
                gerente.calcularSalario()
        );
    }
}