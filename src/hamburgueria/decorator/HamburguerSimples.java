package hamburgueria.decorator;

public class HamburguerSimples implements Hamburguer {

    public float getPreco() {
        return 20.0f;
    }

    public String getDescricao() {
        return "Hamburguer";
    }
}