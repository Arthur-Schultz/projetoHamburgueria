package hamburgueria.tests.mediator;

import hamburgueria.mediator.Atendimento;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AtendimentoTest {

    @Test
    void deveEnviarMensagemParaCozinha() {

        assertEquals(
                "Cozinha recebeu: Pedido 1",
                Atendimento
                        .getInstancia()
                        .enviarParaCozinha(
                                "Pedido 1"
                        )
        );
    }
}