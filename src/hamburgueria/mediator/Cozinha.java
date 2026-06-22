package hamburgueria.mediator;

public class Cozinha
        implements Setor {

    private static Cozinha instancia =
            new Cozinha();

    private Cozinha() {
    }

    public static Cozinha getInstancia() {
        return instancia;
    }

    public String enviarParaAtendimento(
            String mensagem) {

        return Central
                .getInstancia()
                .enviarMensagemAtendimento(
                        mensagem
                );
    }

    public String receberMensagem(
            String mensagem) {

        return "Cozinha recebeu: "
                + mensagem;
    }
}