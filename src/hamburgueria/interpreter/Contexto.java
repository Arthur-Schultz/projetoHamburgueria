package hamburgueria.interpreter;

public class Contexto {

    private String beneficio;

    public Contexto(String beneficio) {
        this.beneficio = beneficio;
    }

    public String getBeneficio() {
        return beneficio;
    }
}