package hamburgueria.observer;

public class Pedido {

    private Observador observador;
    private String status;

    public void setObservador(Observador observador) {
        this.observador = observador;
    }

    public void setStatus(String status) {
        this.status = status;

        if (observador != null) {
            observador.atualizar(status);
        }
    }

    public String getStatus() {
        return status;
    }
}