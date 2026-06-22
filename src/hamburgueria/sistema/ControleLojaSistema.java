package hamburgueria.sistema;

import hamburgueria.command.AbrirLojaTarefa;
import hamburgueria.command.FecharLojaTarefa;
import hamburgueria.command.Gerente;
import hamburgueria.command.Loja;

public class ControleLojaSistema {

    private Loja loja;
    private Gerente gerente;

    public ControleLojaSistema() {
        this.loja = new Loja();
        this.gerente = new Gerente();
    }

    public String abrirLoja() {
        gerente.executarTarefa(new AbrirLojaTarefa(loja));
        return loja.getSituacao();
    }

    public String fecharLoja() {
        gerente.executarTarefa(new FecharLojaTarefa(loja));
        return loja.getSituacao();
    }

    public String desfazerUltimaAcao() {
        gerente.cancelarUltimaTarefa();
        return loja.getSituacao();
    }
}