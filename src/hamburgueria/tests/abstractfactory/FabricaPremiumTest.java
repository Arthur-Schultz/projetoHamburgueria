package hamburgueria.tests.abstractfactory;

import hamburgueria.abstractfactory.FabricaPremium;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FabricaPremiumTest {

    @Test
    void deveCriarBatataEspecial() {

        assertEquals(
                "Batata Especial",
                new FabricaPremium()
                        .criarBatata()
                        .getNome()
        );
    }

    @Test
    void deveCriarMilkshake() {

        assertEquals(
                "Milkshake",
                new FabricaPremium()
                        .criarBebida()
                        .getNome()
        );
    }
}