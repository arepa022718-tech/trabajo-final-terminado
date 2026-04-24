package retails.dominio;

public class Item {

    private String etiqueta;
    private double costo;
    private int stock;

    public Item(String etiqueta, double costo) {
        this.etiqueta = etiqueta;
        this.costo = costo;
        this.stock = 3;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public double getCosto() {
        return costo;
    }

    public int getStock() {
        return stock;
    }

    public void reducirStock() {
        if (stock > 0) stock--;
    }

    public void aumentarStock(int cantidad) {
        stock += cantidad;
    }

    @Override
    public String toString() {
        return etiqueta + " ($" + costo + ") (Stock: " + stock + ")";
    }
}