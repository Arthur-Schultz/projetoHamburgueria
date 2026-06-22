package hamburgueria.memento;

public class PedidoPreparando implements EstadoPedido {

    private PedidoPreparando() {
    }

    private static PedidoPreparando instance =
            new PedidoPreparando();

    public static PedidoPreparando getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Preparando";
    }
}