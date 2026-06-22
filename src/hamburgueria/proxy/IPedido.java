package hamburgueria.proxy;

import java.util.List;

public interface IPedido {

    List<String> obterDadosCliente();

    List<Float> obterDadosFinanceiros(Funcionario funcionario);
}