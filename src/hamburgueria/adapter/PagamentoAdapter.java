package hamburgueria.adapter;

public class PagamentoAdapter extends PagamentoSistema {

    private IPagamento pagamento;

    public PagamentoAdapter(IPagamento pagamento) {
        this.pagamento = pagamento;
    }

    public String recuperarPagamento() {

        if (this.getCodigo() == 1) {
            pagamento.setPagamento("PIX");
        }
        else {
            pagamento.setPagamento("CARTAO");
        }

        return pagamento.getPagamento();
    }

    public void salvarPagamento() {

        if (pagamento.getPagamento().equals("PIX")) {
            this.setCodigo(1);
        }
        else {
            this.setCodigo(2);
        }
    }
}