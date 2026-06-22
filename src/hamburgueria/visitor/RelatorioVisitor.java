package hamburgueria.visitor;

public class RelatorioVisitor implements Visitor {

    public String exibirCliente(Cliente cliente) {
        return "Cliente: " + cliente.getNome();
    }

    public String exibirFuncionario(Funcionario funcionario) {
        return "Funcionario: " + funcionario.getNome();
    }

    public String exibirPedido(Pedido pedido) {
        return "Pedido: " + pedido.getNumero();
    }
}