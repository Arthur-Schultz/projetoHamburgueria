package hamburgueria.sistema;

import hamburgueria.abstractfactory.FabricaPremium;
import hamburgueria.builder.PedidoBuilder;
import hamburgueria.decorator.Bacon;
import hamburgueria.decorator.HamburguerSimples;
import hamburgueria.factorymethod.HamburguerFactory;
import hamburgueria.observer.Cliente;
import hamburgueria.observer.Pedido;
import hamburgueria.strategy.CalculadoraDesconto;
import hamburgueria.strategy.DescontoPix;

public class FluxoPedidoFacade {

    public PedidoSistema criarPedidoCompleto() {

        hamburgueria.builder.Pedido pedidoBase = new PedidoBuilder()
                .setNumero(1)
                .setCliente("Arthur")
                .setHamburguer("Tradicional")
                .setBebida("Refrigerante")
                .setValor(35.0f)
                .build();

        String hamburguer = HamburguerFactory
                .obterHamburguer("Tradicional")
                .preparar();

        String combo = new FabricaPremium()
                .criarBebida()
                .getNome();

        String adicional = new Bacon(
                new HamburguerSimples()
        ).getDescricao();

        float valorFinal = new CalculadoraDesconto(
                pedidoBase.getValor()
        ).calcular(
                new DescontoPix()
        );

        Cliente cliente = new Cliente();

        Pedido pedidoObserver = new Pedido();
        pedidoObserver.setObservador(cliente);
        pedidoObserver.setStatus("Pronto");

        return new PedidoSistema(
                pedidoBase.getCliente(),
                hamburguer,
                combo,
                adicional,
                valorFinal,
                cliente.getStatus()
        );
    }
}