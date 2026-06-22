package hamburgueria;

import hamburgueria.sistema.FluxoPedidoFacade;
import hamburgueria.sistema.PedidoSistema;

public class Main {

    public static void main(String[] args) {

        PedidoSistema pedido =
                new FluxoPedidoFacade()
                        .criarPedidoCompleto();

        System.out.println("=================================");
        System.out.println("      HAMBURGUERIA PATTERNS");
        System.out.println("=================================");
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Hamburguer: " + pedido.getHamburguer());
        System.out.println("Combo: " + pedido.getCombo());
        System.out.println("Adicional: " + pedido.getAdicional());
        System.out.println("Valor Final: R$ " + pedido.getValorFinal());
        System.out.println("Status: " + pedido.getStatus());
        System.out.println("=================================");
    }
}