package hamburgueria.tests.interpreter;

import hamburgueria.interpreter.Contexto;
import hamburgueria.interpreter.Pix;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PixTest {

    @Test
    void deveReconhecerPix() {

        assertTrue(
                new Pix().interpretar(
                        new Contexto("PIX")
                )
        );
    }
}