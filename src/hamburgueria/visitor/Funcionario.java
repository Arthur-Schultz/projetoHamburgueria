package hamburgueria.visitor;

public class Funcionario implements Pessoa {

    private String nome;

    public Funcionario(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirFuncionario(this);
    }
}