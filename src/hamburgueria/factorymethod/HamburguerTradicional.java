package hamburgueria.factorymethod;

public class HamburguerTradicional implements IHamburguer {

    public String preparar() {
        return "Hambúrguer tradicional preparado";
    }

    public String cancelar() {
        return "Hambúrguer tradicional cancelado";
    }
}