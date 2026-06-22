package hamburgueria.tests.visitor;

import hamburgueria.visitor.Funcionario;
import hamburgueria.visitor.RelatorioVisitor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FuncionarioTest {

    @Test
    void deveExibirFuncionario() {

        assertEquals(
                "Funcionario: Carlos",
                new Funcionario("Carlos")
                        .aceitar(
                                new RelatorioVisitor()
                        )
        );
    }
}