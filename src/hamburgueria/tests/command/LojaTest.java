package hamburgueria.tests.command;

import hamburgueria.command.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LojaTest {

    @Test
    void deveAbrirLoja() {

        Loja loja = new Loja();

        Gerente gerente =
                new Gerente();

        gerente.executarTarefa(
                new AbrirLojaTarefa(loja)
        );

        assertEquals(
                "Loja aberta",
                loja.getSituacao()
        );
    }

    @Test
    void deveFecharLoja() {

        Loja loja = new Loja();

        Gerente gerente =
                new Gerente();

        gerente.executarTarefa(
                new FecharLojaTarefa(loja)
        );

        assertEquals(
                "Loja fechada",
                loja.getSituacao()
        );
    }

    @Test
    void deveCancelarUltimaTarefa() {

        Loja loja = new Loja();

        Gerente gerente =
                new Gerente();

        gerente.executarTarefa(
                new AbrirLojaTarefa(loja)
        );

        gerente.cancelarUltimaTarefa();

        assertEquals(
                "Loja fechada",
                loja.getSituacao()
        );
    }
}