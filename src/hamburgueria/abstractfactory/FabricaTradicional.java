package hamburgueria.abstractfactory;

public class FabricaTradicional implements FabricaCombo {

    public Item criarBatata() {
        return new Batata("Batata Tradicional");
    }

    public Item criarBebida() {
        return new Bebida("Refrigerante");
    }
}