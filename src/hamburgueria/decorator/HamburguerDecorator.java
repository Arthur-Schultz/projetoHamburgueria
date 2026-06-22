package hamburgueria.decorator;

public abstract class HamburguerDecorator implements Hamburguer {

    private Hamburguer hamburguer;

    public HamburguerDecorator(Hamburguer hamburguer) {
        this.hamburguer = hamburguer;
    }

    public Hamburguer getHamburguer() {
        return hamburguer;
    }

    public abstract float getValorAdicional();

    public abstract String getNomeAdicional();

    public float getPreco() {
        return hamburguer.getPreco() + getValorAdicional();
    }

    public String getDescricao() {
        return hamburguer.getDescricao() + " + " + getNomeAdicional();
    }
}