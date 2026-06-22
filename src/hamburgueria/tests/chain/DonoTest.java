package hamburgueria.tests.chain;

import hamburgueria.chain.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DonoTest {

    @Test
    void deveSerAtendidoPeloDono() {

        Funcionario funcionario =
                new Atendente(
                        new Gerente(
                                new Dono(null)
                        )
                );

        assertEquals(
                "Dono",
                funcionario.atender(
                        new Reclamacao(3)
                )
        );
    }
}