package hamburgueria.adapter;

public class Pedido {

    IPagamento pagamento;
    PagamentoAdapter adapter;

    public Pedido() {

        pagamento = new PagamentoPix();

        adapter =
                new PagamentoAdapter(
                        pagamento
                );
    }

    public void setPagamento(
            String formaPagamento) {

        pagamento.setPagamento(
                formaPagamento
        );

        adapter.salvarPagamento();
    }

    public String getPagamento() {

        return adapter.recuperarPagamento();
    }

    public int getCodigoPagamento() {

        return adapter.getCodigo();
    }
}