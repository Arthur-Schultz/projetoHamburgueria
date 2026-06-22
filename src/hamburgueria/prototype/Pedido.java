package hamburgueria.prototype;

public class Pedido implements Cloneable {

    private int numero;
    private String cliente;
    private EnderecoEntrega endereco;

    public Pedido(
            int numero,
            String cliente,
            EnderecoEntrega endereco) {

        this.numero = numero;
        this.cliente = cliente;
        this.endereco = endereco;
    }

    public int getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public EnderecoEntrega getEndereco() {
        return endereco;
    }

    @Override
    public Pedido clone()
            throws CloneNotSupportedException {

        Pedido pedidoClone =
                (Pedido) super.clone();

        pedidoClone.endereco =
                (EnderecoEntrega)
                        pedidoClone.endereco.clone();

        return pedidoClone;
    }
}