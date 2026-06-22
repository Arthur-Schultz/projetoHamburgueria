package hamburgueria.decorator;

public class Queijo extends HamburguerDecorator {

    public Queijo(Hamburguer hamburguer) {
        super(hamburguer);
    }

    public float getValorAdicional() {
        return 3.0f;
    }

    public String getNomeAdicional() {
        return "Queijo";
    }
}