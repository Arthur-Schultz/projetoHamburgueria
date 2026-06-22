package hamburgueria.state;

public class Pedido {

    private EstadoPedido estado;

    public Pedido() {
        this.estado =
                PedidoRecebido.getInstance();
    }

    public void setEstado(
            EstadoPedido estado) {

        this.estado = estado;
    }

    public boolean preparar() {
        return estado.preparar(this);
    }

    public boolean finalizar() {
        return estado.finalizar(this);
    }

    public String getEstado() {
        return estado.getEstado();
    }
}