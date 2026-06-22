package hamburgueria.chain;

public abstract class Funcionario {

    protected Funcionario superior;

    public Funcionario(Funcionario superior) {
        this.superior = superior;
    }

    public abstract String getCargo();

    public abstract int getNivelAtendimento();

    public String atender(Reclamacao reclamacao) {

        if (reclamacao.getNivel() <= getNivelAtendimento()) {
            return getCargo();
        }

        if (superior != null) {
            return superior.atender(reclamacao);
        }

        return "Sem atendimento";
    }
}