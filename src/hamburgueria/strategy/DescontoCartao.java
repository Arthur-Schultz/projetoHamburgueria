package hamburgueria.strategy;

public class DescontoCartao implements Desconto {

    public float calcular(float valor) {
        return valor * 0.95f;
    }
}