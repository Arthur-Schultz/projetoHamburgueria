package hamburgueria.observer;

public class Cliente implements Observador {

    private String status;

    public String getStatus() {
        return status;
    }

    public void atualizar(String status) {
        this.status = status;
    }
}