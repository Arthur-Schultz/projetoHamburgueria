package hamburgueria.chain;

public class Gerente extends Funcionario {

    public Gerente(Funcionario superior) {
        super(superior);
    }

    public String getCargo() {
        return "Gerente";
    }

    public int getNivelAtendimento() {
        return 2;
    }
}