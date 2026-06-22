package hamburgueria.templatemethod;

public class Hamburguer extends Produto {

    protected String montar() {
        return "Hamburguer montado";
    }

    protected String embalar() {
        return "Hamburguer embalado";
    }
}