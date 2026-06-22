package hamburgueria.command;

public class AbrirLojaTarefa implements Tarefa {

    private Loja loja;

    public AbrirLojaTarefa(Loja loja) {
        this.loja = loja;
    }

    public void executar() {
        loja.abrir();
    }

    public void cancelar() {
        loja.fechar();
    }
}