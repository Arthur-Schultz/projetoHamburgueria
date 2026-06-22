package hamburgueria.tests.decorator;

import hamburgueria.decorator.Bacon;
import hamburgueria.decorator.HamburguerSimples;
import hamburgueria.decorator.Queijo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BaconQueijoTest {

    @Test
    void deveRetornarPrecoComBaconEQueijo() {

        assertEquals(
                28.0f,
                new Queijo(
                        new Bacon(
                                new HamburguerSimples()
                        )
                ).getPreco()
        );
    }
}