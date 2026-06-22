package hamburgueria.tests.chain;

import hamburgueria.chain.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GerenteTest {

    @Test
    void deveSerAtendidoPeloGerente() {

        Funcionario funcionario =
                new Atendente(
                        new Gerente(
                                new Dono(null)
                        )
                );

        assertEquals(
                "Gerente",
                funcionario.atender(
                        new Reclamacao(2)
                )
        );
    }
}