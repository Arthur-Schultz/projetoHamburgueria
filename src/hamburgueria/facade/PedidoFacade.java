package hamburgueria.facade;

public class PedidoFacade {

    public boolean finalizarPedido() {

        if (!new Pagamento().processarPagamento()) {
            return false;
        }

        if (!new Estoque().verificarIngredientes()) {
            return false;
        }

        return new Cozinha().prepararPedido();
    }
}