package hamburgueria.state;

public abstract class EstadoPedido {

    public abstract String getEstado();

    public boolean preparar(Pedido pedido) {
        return false;
    }

    public boolean finalizar(Pedido pedido) {
        return false;
    }
}