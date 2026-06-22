package hamburgueria.tests.sistema;

import hamburgueria.sistema.ControleLojaSistema;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ControleLojaSistemaTest {

    @Test
    void deveAbrirLoja() {
        assertEquals(
                "Loja aberta",
                new ControleLojaSistema()
                        .abrirLoja()
        );
    }

    @Test
    void deveFecharLoja() {
        assertEquals(
                "Loja fechada",
                new ControleLojaSistema()
                        .fecharLoja()
        );
    }

    @Test
    void deveDesfazerUltimaAcao() {
        ControleLojaSistema sistema = new ControleLojaSistema();
        sistema.abrirLoja();

        assertEquals(
                "Loja fechada",
                sistema.desfazerUltimaAcao()
        );
    }
}