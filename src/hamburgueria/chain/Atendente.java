package hamburgueria.chain;

public class Atendente extends Funcionario {

    public Atendente(Funcionario superior) {
        super(superior);
    }

    public String getCargo() {
        return "Atendente";
    }

    public int getNivelAtendimento() {
        return 1;
    }
}