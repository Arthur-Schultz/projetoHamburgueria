package hamburgueria.builder;

public class MainBuilder {

    public static void main(String[] args) {

        Pedido pedido = new PedidoBuilder()
                .setNumero(1)
                .setCliente("Arthur")
                .setHamburguer("X-Bacon")
                .setBebida("Coca-Cola")
                .setValor(35.0f)
                .build();

        System.out.println(pedido.getCliente());
    }
}