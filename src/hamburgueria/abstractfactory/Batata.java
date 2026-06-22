package hamburgueria.abstractfactory;

public class Batata implements Item {

    private String nome;

    public Batata(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}