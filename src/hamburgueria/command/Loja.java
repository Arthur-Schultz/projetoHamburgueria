package hamburgueria.command;

public class Loja {

    private String situacao;

    public String getSituacao() {
        return situacao;
    }

    public void abrir() {
        this.situacao = "Loja aberta";
    }

    public void fechar() {
        this.situacao = "Loja fechada";
    }
}