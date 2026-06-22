package hamburgueria.factorymethod;

public class HamburguerArtesanal implements IHamburguer {

    public String preparar() {
        return "Hambúrguer artesanal preparado";
    }

    public String cancelar() {
        return "Hambúrguer artesanal cancelado";
    }
}