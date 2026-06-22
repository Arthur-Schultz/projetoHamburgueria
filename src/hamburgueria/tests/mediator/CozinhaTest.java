package hamburgueria.tests.mediator;

import hamburgueria.mediator.Cozinha;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CozinhaTest {

    @Test
    void deveEnviarMensagemParaAtendimento() {

        assertEquals(
                "Atendimento recebeu: Pedido pronto",
                Cozinha
                        .getInstancia()
                        .enviarParaAtendimento(
                                "Pedido pronto"
                        )
        );
    }
}