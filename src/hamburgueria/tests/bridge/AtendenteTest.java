package hamburgueria.tests.bridge;

import hamburgueria.bridge.Atendente;
import hamburgueria.bridge.Junior;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AtendenteTest {

    @Test
    void deveCalcularSalarioAtendenteJunior() {

        Atendente atendente = new Atendente(1000f);
        atendente.setNivel(new Junior());

        assertEquals(
                1100f,
                atendente.calcularSalario()
        );
    }
}