package hamburgueria.interpreter;

public class Vip implements Expressao {

    public boolean interpretar(Contexto contexto) {
        return contexto.getBeneficio().contains("VIP");
    }
}