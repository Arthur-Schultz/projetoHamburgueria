package hamburgueria.state;

public class PedidoRecebido extends EstadoPedido {

    private PedidoRecebido() {
    }

    private static PedidoRecebido instance =
            new PedidoRecebido();

    public static PedidoRecebido getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Recebido";
    }

    public boolean preparar(Pedido pedido) {
        pedido.setEstado(
                PedidoPreparando.getInstance()
        );
        return true;
    }
}