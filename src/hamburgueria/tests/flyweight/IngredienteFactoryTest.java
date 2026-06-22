package hamburgueria.tests.flyweight;

import hamburgueria.flyweight.Hamburguer;
import hamburgueria.flyweight.IngredienteFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredienteFactoryTest {

    @Test
    void deveCompartilharIngredientes() {

        Hamburguer hamburguer1 =
                new Hamburguer();

        hamburguer1.adicionarIngrediente(
                "Bacon"
        );

        Hamburguer hamburguer2 =
                new Hamburguer();

        hamburguer2.adicionarIngrediente(
                "Bacon"
        );

        assertEquals(
                1,
                IngredienteFactory
                        .getTotalIngredientes()
        );
    }
}