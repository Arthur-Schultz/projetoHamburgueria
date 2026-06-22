package hamburgueria.factorymethod;

public class HamburguerFactory {

    public static IHamburguer obterHamburguer(String hamburguer) {

        Class classe = null;
        Object objeto = null;

        try {
            classe = Class.forName("hamburgueria.factorymethod.Hamburguer" + hamburguer);
            objeto = classe.getDeclaredConstructor().newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Hambúrguer inexistente");
        }

        if (!(objeto instanceof IHamburguer)) {
            throw new IllegalArgumentException("Hambúrguer inválido");
        }

        return (IHamburguer) objeto;
    }
}