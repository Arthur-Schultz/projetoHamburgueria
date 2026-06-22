package hamburgueria.tests.decorator;

import hamburgueria.decorator.Bacon;
import hamburgueria.decorator.HamburguerSimples;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BaconTest {

    @Test
    void deveRetornarPrecoComBacon() {

        assertEquals(
                25.0f,
                new Bacon(
                        new HamburguerSimples()
                ).getPreco()
        );
    }
}