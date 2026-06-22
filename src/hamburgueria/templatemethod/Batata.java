package hamburgueria.templatemethod;

public class Batata extends Produto {

    protected String montar() {
        return "Batata preparada";
    }

    protected String embalar() {
        return "Batata embalada";
    }
}