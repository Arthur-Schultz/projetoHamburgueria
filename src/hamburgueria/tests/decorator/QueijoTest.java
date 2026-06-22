package hamburgueria.tests.decorator;

import hamburgueria.decorator.HamburguerSimples;
import hamburgueria.decorator.Queijo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class QueijoTest {

    @Test
    void deveRetornarPrecoComQueijo() {

        assertEquals(
                23.0f,
                new Queijo(
                        new HamburguerSimples()
                ).getPreco()
        );
    }
}