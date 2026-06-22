package hamburgueria.composite;

public class Produto extends Item {

    public Produto(String nome) {
        super(nome);
    }

    public String getDescricao() {
        return getNome();
    }
}