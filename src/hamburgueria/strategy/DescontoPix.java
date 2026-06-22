package hamburgueria.strategy;

public class DescontoPix implements Desconto {

    public float calcular(float valor) {
        return valor * 0.9f;
    }
}