package hamburgueria.flyweight;

import java.util.ArrayList;
import java.util.List;

public class Hamburguer {

    private List<Ingrediente> ingredientes =
            new ArrayList<>();

    public void adicionarIngrediente(
            String nome) {

        Ingrediente ingrediente =
                IngredienteFactory
                        .getIngrediente(nome);

        ingredientes.add(ingrediente);
    }
}