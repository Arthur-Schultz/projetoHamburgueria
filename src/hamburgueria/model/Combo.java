package hamburgueria.model;

public class Combo {

    private String nome;
    private float preco;

    public Combo(String nome, float preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public float getPreco() {
        return preco;
    }
}