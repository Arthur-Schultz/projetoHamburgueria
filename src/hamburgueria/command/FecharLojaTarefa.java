package hamburgueria.command;

public class FecharLojaTarefa implements Tarefa {

    private Loja loja;

    public FecharLojaTarefa(Loja loja) {
        this.loja = loja;
    }

    public void executar() {
        loja.fechar();
    }

    public void cancelar() {
        loja.abrir();
    }
}