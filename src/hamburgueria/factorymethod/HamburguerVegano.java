package hamburgueria.factorymethod;

public class HamburguerVegano implements IHamburguer {

    public String preparar() {
        return "Hambúrguer vegano preparado";
    }

    public String cancelar() {
        return "Hambúrguer vegano cancelado";
    }
}