package hamburgueria.abstractfactory;

public class FabricaPremium implements FabricaCombo {

    public Item criarBatata() {
        return new Batata("Batata Especial");
    }

    public Item criarBebida() {
        return new Bebida("Milkshake");
    }
}