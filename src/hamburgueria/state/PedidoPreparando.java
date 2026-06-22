package hamburgueria.state;

public class PedidoPreparando extends EstadoPedido {

    private PedidoPreparando() {
    }

    private static PedidoPreparando instance =
            new PedidoPreparando();

    public static PedidoPreparando getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Preparando";
    }

    public boolean finalizar(Pedido pedido) {
        pedido.setEstado(
                PedidoPronto.getInstance()
        );
        return true;
    }
}