package hamburgueria.tests.factorymethod;

import hamburgueria.factorymethod.HamburguerFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HamburguerFactoryTest {

    @Test
    void devePrepararHamburguerTradicional() {
        assertEquals("Hambúrguer tradicional preparado", HamburguerFactory.obterHamburguer("Tradicional").preparar());
    }

    @Test
    void deveCancelarHamburguerArtesanal() {
        assertEquals("Hambúrguer artesanal cancelado", HamburguerFactory.obterHamburguer("Artesanal").cancelar());
    }

    @Test
    void devePrepararHamburguerVegano() {
        assertEquals("Hambúrguer vegano preparado", HamburguerFactory.obterHamburguer("Vegano").preparar());
    }
}