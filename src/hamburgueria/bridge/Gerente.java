package hamburgueria.bridge;

public class Gerente extends Cargo {

    public Gerente(float salarioBase) {
        super(salarioBase);
    }

    public float calcularSalario() {
        return salarioBase * 2 * (1 + nivel.adicional());
    }
}