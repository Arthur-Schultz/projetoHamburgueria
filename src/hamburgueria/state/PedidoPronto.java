package hamburgueria.state;

public class PedidoPronto extends EstadoPedido {

    private PedidoPronto() {
    }

    private static PedidoPronto instance =
            new PedidoPronto();

    public static PedidoPronto getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Pronto";
    }
}