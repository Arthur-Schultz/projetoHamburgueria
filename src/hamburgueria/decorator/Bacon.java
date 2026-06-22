package hamburgueria.decorator;

public class Bacon extends HamburguerDecorator {

    public Bacon(Hamburguer hamburguer) {
        super(hamburguer);
    }

    public float getValorAdicional() {
        return 5.0f;
    }

    public String getNomeAdicional() {
        return "Bacon";
    }
}