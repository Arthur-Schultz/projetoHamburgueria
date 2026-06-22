package hamburgueria.visitor;

public interface Visitor {

    String exibirCliente(Cliente cliente);

    String exibirFuncionario(Funcionario funcionario);

    String exibirPedido(Pedido pedido);
}