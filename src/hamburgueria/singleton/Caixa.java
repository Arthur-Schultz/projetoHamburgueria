package hamburgueria.singleton;

public class Caixa {

    private static Caixa instancia = new Caixa();

    private Caixa() {
    }

    public static Caixa getInstancia() {
        return instancia;
    }
}