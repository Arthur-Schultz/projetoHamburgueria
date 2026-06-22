package hamburgueria.memento;

public class PedidoRecebido implements EstadoPedido {

    private PedidoRecebido() {
    }

    private static PedidoRecebido instance =
            new PedidoRecebido();

    public static PedidoRecebido getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Recebido";
    }
}