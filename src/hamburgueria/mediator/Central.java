package hamburgueria.mediator;

public class Central {

    private static Central instancia =
            new Central();

    private Central() {
    }

    public static Central getInstancia() {
        return instancia;
    }

    public String enviarMensagemCozinha(
            String mensagem) {

        return Cozinha
                .getInstancia()
                .receberMensagem(
                        mensagem
                );
    }

    public String enviarMensagemAtendimento(
            String mensagem) {

        return Atendimento
                .getInstancia()
                .receberMensagem(
                        mensagem
                );
    }
}