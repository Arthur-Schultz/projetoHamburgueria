package hamburgueria.tests.strategy;

import hamburgueria.strategy.CalculadoraDesconto;
import hamburgueria.strategy.DescontoPix;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DescontoPixTest {

    @Test
    void deveAplicarDescontoPix() {

        assertEquals(
                90.0f,
                new CalculadoraDesconto(100.0f)
                        .calcular(new DescontoPix())
        );
    }
}