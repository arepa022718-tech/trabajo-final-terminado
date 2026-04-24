package retails.dominio;

import java.util.LinkedList;

public class BolsaCompras {

    private LinkedList<Item> lista = new LinkedList<>();

    public void meter(Item item) {
        lista.add(item);
    }

    public boolean sinContenido() {
        return lista.isEmpty();
    }

    public double totalizar() {
        double suma = 0;
        for (Item i : lista) {
            suma += i.getCosto();
        }
        return suma;
    }

    public void imprimir() {
        if (lista.isEmpty()) {
            System.out.println("Carrito vacío");
            return;
        }

        for (Item i : lista) {
            System.out.println("- " + i);
        }

        System.out.println("Total: $" + totalizar());
    }
}