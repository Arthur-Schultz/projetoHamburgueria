package hamburgueria.prototype;

public class EnderecoEntrega implements Cloneable {

    private String rua;
    private Integer numero;

    public EnderecoEntrega(
            String rua,
            Integer numero) {

        this.rua = rua;
        this.numero = numero;
    }

    public String getRua() {
        return rua;
    }

    public Integer getNumero() {
        return numero;
    }

    @Override
    public Object clone()
            throws CloneNotSupportedException {

        return super.clone();
    }

    @Override
    public String toString() {

        return "EnderecoEntrega{" +
                "rua='" + rua + '\'' +
                ", numero=" + numero +
                '}';
    }
}