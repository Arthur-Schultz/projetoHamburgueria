package hamburgueria.memento;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private EstadoPedido estado;

    private List<EstadoPedido> historico =
            new ArrayList<>();

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(
            EstadoPedido estado) {

        this.estado = estado;
        this.historico.add(estado);
    }

    public void restaurarEstado(
            int indice) {

        this.estado =
                this.historico.get(indice);
    }
}