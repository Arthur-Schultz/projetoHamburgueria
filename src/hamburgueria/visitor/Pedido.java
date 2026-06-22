package hamburgueria.visitor;

public class Pedido implements Pessoa {

    private int numero;

    public Pedido(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirPedido(this);
    }
}