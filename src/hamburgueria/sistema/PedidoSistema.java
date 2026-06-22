package hamburgueria.sistema;

public class PedidoSistema {

    private String cliente;
    private String hamburguer;
    private String combo;
    private String adicional;
    private float valorFinal;
    private String status;

    public PedidoSistema(String cliente, String hamburguer, String combo, String adicional, float valorFinal, String status) {
        this.cliente = cliente;
        this.hamburguer = hamburguer;
        this.combo = combo;
        this.adicional = adicional;
        this.valorFinal = valorFinal;
        this.status = status;
    }

    public String getCliente() {
        return cliente;
    }

    public String getHamburguer() {
        return hamburguer;
    }

    public String getCombo() {
        return combo;
    }

    public String getAdicional() {
        return adicional;
    }

    public float getValorFinal() {
        return valorFinal;
    }

    public String getStatus() {
        return status;
    }
}