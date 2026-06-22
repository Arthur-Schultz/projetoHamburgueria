package hamburgueria.tests.composite;

import hamburgueria.composite.Combo;
import hamburgueria.composite.Produto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ComboTest {

    @Test
    void deveRetornarDescricaoCombo() {

        Combo combo = new Combo("Combo Família");

        combo.addItem(
                new Produto("Hamburguer")
        );

        combo.addItem(
                new Produto("Batata")
        );

        combo.addItem(
                new Produto("Refrigerante")
        );

        assertEquals(
                "Combo Família - Hamburguer - Batata - Refrigerante",
                combo.getDescricao()
        );
    }
}