package hamburgueria.proxy;

import java.util.List;

public class PedidoProxy implements IPedido {

    private Pedido pedido;

    private Integer numero;

    public PedidoProxy(Integer numero) {
        this.numero = numero;
    }

    @Override
    public List<String> obterDadosCliente() {

        if (pedido == null) {
            pedido = new Pedido(numero);
        }

        return pedido.obterDadosCliente();
    }

    @Override
    public List<Float> obterDadosFinanceiros(
            Funcionario funcionario) {

        if (!funcionario.isGerente()) {
            throw new IllegalArgumentException(
                    "Funcionário não autorizado"
            );
        }

        if (pedido == null) {
            pedido = new Pedido(numero);
        }

        return pedido.obterDadosFinanceiros(
                funcionario
        );
    }
}