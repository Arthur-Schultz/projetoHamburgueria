package hamburgueria.iterator;

import java.util.Iterator;

public class ContadorPedidos {

    public static Integer contarPedidos(
            ListaPedidos listaPedidos) {

        int quantidade = 0;

        for (Iterator<Pedido> p =
             listaPedidos.iterator();
             p.hasNext();) {

            quantidade++;
            p.next();
        }

        return quantidade;
    }
}