package hamburgueria.abstractfactory;

public class Bebida implements Item {

    private String nome;

    public Bebida(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}