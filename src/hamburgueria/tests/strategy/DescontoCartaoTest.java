package hamburgueria.tests.strategy;

import hamburgueria.strategy.CalculadoraDesconto;
import hamburgueria.strategy.DescontoCartao;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DescontoCartaoTest {

    @Test
    void deveAplicarDescontoCartao() {

        assertEquals(
                95.0f,
                new CalculadoraDesconto(100.0f)
                        .calcular(new DescontoCartao())
        );
    }
}