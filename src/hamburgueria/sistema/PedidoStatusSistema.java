package hamburgueria.sistema;

public class PedidoStatusSistema {

    private hamburgueria.state.Pedido pedido;

    public PedidoStatusSistema() {
        this.pedido = new hamburgueria.state.Pedido();
    }

    public String prepararPedido() {
        pedido.preparar();
        return pedido.getEstado();
    }

    public String finalizarPedido() {
        pedido.preparar();
        pedido.finalizar();
        return pedido.getEstado();
    }
}