package hamburgueria.proxy;

import java.util.Arrays;
import java.util.List;

public class Pedido implements IPedido {

    private Integer numero;
    private String cliente;
    private String endereco;
    private Float valorVenda;
    private Float custo;

    public Pedido(Integer numero) {

        this.numero = numero;

        Pedido objeto = BD.getPedido(numero);

        this.cliente = objeto.cliente;
        this.endereco = objeto.endereco;
        this.valorVenda = objeto.valorVenda;
        this.custo = objeto.custo;
    }

    public Pedido(
            Integer numero,
            String cliente,
            String endereco,
            Float valorVenda,
            Float custo) {

        this.numero = numero;
        this.cliente = cliente;
        this.endereco = endereco;
        this.valorVenda = valorVenda;
        this.custo = custo;
    }

    public Integer getNumero() {
        return numero;
    }

    @Override
    public List<String> obterDadosCliente() {

        return Arrays.asList(
                this.cliente,
                this.endereco
        );
    }

    @Override
    public List<Float> obterDadosFinanceiros(
            Funcionario funcionario) {

        return Arrays.asList(
                this.valorVenda,
                this.custo
        );
    }
}