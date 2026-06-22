package hamburgueria.mediator;

public class Atendimento
        implements Setor {

    private static Atendimento instancia =
            new Atendimento();

    private Atendimento() {
    }

    public static Atendimento getInstancia() {
        return instancia;
    }

    public String enviarParaCozinha(
            String mensagem) {

        return Central
                .getInstancia()
                .enviarMensagemCozinha(
                        mensagem
                );
    }

    public String receberMensagem(
            String mensagem) {

        return "Atendimento recebeu: "
                + mensagem;
    }
}