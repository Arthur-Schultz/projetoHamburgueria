package hamburgueria.sistema;

public class SistemaHamburgueria {

    private static SistemaHamburgueria instancia = new SistemaHamburgueria();

    private SistemaHamburgueria() {
    }

    public static SistemaHamburgueria getInstancia() {
        return instancia;
    }

    public String iniciar() {
        return "Sistema da hamburgueria iniciado";
    }
}