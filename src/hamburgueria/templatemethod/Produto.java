package hamburgueria.templatemethod;

public abstract class Produto {

    public String preparar() {
        return montar() + " - " + embalar();
    }

    protected abstract String montar();

    protected abstract String embalar();
}