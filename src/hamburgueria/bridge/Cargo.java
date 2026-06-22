package hamburgueria.bridge;

public abstract class Cargo {

    protected NivelExperiencia nivel;
    protected float salarioBase;

    public Cargo(float salarioBase) {
        this.salarioBase = salarioBase;
    }

    public void setNivel(NivelExperiencia nivel) {
        this.nivel = nivel;
    }

    public abstract float calcularSalario();
}