package hamburgueria.tests.abstractfactory;

import hamburgueria.abstractfactory.FabricaTradicional;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FabricaTradicionalTest {

    @Test
    void deveCriarBatataTradicional() {

        assertEquals(
                "Batata Tradicional",
                new FabricaTradicional()
                        .criarBatata()
                        .getNome()
        );
    }

    @Test
    void deveCriarRefrigerante() {

        assertEquals(
                "Refrigerante",
                new FabricaTradicional()
                        .criarBebida()
                        .getNome()
        );
    }
}