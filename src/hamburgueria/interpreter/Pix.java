package hamburgueria.interpreter;

public class Pix implements Expressao {

    public boolean interpretar(Contexto contexto) {
        return contexto.getBeneficio().contains("PIX");
    }
}