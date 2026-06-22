package hamburgueria.model;

public class Pedido {

    private int numero;
    private Cliente cliente;
    private float valorTotal;

    public Pedido(int numero, Cliente cliente, float valorTotal) {
        this.numero = numero;
        this.cliente = cliente;
        this.valorTotal = valorTotal;
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public float getValorTotal() {
        return valorTotal;
    }
}