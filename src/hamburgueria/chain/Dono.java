package hamburgueria.chain;

public class Dono extends Funcionario {

    public Dono(Funcionario superior) {
        super(superior);
    }

    public String getCargo() {
        return "Dono";
    }

    public int getNivelAtendimento() {
        return 3;
    }
}