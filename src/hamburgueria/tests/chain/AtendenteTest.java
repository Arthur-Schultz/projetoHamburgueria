package hamburgueria.tests.chain;

import hamburgueria.chain.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AtendenteTest {

    @Test
    void deveSerAtendidoPeloAtendente() {

        Funcionario funcionario =
                new Atendente(
                        new Gerente(
                                new Dono(null)
                        )
                );

        assertEquals(
                "Atendente",
                funcionario.atender(
                        new Reclamacao(1)
                )
        );
    }
}