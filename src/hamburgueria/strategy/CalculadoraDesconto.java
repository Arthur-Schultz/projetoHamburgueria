package hamburgueria.strategy;

public class CalculadoraDesconto {

    private float valor;

    public CalculadoraDesconto(float valor) {
        this.valor = valor;
    }

    public float calcular(Desconto desconto) {
        return desconto.calcular(valor);
    }
}