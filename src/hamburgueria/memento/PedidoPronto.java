package hamburgueria.memento;

public class PedidoPronto implements EstadoPedido {

    private PedidoPronto() {
    }

    private static PedidoPronto instance =
            new PedidoPronto();

    public static PedidoPronto getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Pronto";
    }
}