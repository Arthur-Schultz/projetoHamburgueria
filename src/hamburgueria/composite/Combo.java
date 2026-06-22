package hamburgueria.composite;

import java.util.ArrayList;
import java.util.List;

public class Combo extends Item {

    private List<Item> itens;

    public Combo(String nome) {
        super(nome);
        this.itens = new ArrayList<>();
    }

    public void addItem(Item item) {
        itens.add(item);
    }

    public String getDescricao() {

        String descricao = getNome();

        for (Item item : itens) {
            descricao += " - " + item.getDescricao();
        }

        return descricao;
    }
}