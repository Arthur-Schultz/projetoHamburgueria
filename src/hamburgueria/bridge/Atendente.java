package hamburgueria.bridge;

public class Atendente extends Cargo {

    public Atendente(float salarioBase) {
        super(salarioBase);
    }

    public float calcularSalario() {
        return salarioBase * (1 + nivel.adicional());
    }
}