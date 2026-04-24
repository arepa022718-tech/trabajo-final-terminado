package retails.logica;

import retails.dominio.*;
import java.util.*;

public class GestorTienda {

    private Map<String, Persona> usuarios = new HashMap<>();
    private Map<String, ArrayList<Item>> inventario = new HashMap<>();

    private final String CLAVE_ADMIN = "admin123";

    public void cargarDatosIniciales() {

        inventario.put("Limpieza", new ArrayList<>(Arrays.asList(
                new Item("Detergente", 12000),
                new Item("Cloro", 8000),
                new Item("Jabón", 5000),
                new Item("Esponja", 3000),
                new Item("Ambientador", 9000)
        )));

        inventario.put("Comida", new ArrayList<>(Arrays.asList(
                new Item("Arroz", 4000),
                new Item("Pollo", 15000),
                new Item("Leche", 3500),
                new Item("Pan", 2500),
                new Item("Huevos", 12000)
        )));

        inventario.put("Tecnologia", new ArrayList<>(Arrays.asList(
                new Item("Mouse", 25000),
                new Item("Teclado", 50000),
                new Item("Audifonos", 30000),
                new Item("USB", 20000),
                new Item("Cargador", 40000)
        )));
    }

    public Persona login(String user, String pass) {
        Persona p = usuarios.get(user);
        if (p != null && p.getClave().equals(pass)) return p;
        return null;
    }

    public boolean registrar(String user, String pass, int opcionRol, String claveAdminIngresada) {

        if (usuarios.containsKey(user)) return false;

        Rol rol;

        if (opcionRol == 2) {
            if (!CLAVE_ADMIN.equals(claveAdminIngresada)) return false;
            rol = Rol.ADMINISTRADOR;
        } else {
            rol = Rol.USUARIO;
        }

        usuarios.put(user, new Persona(user, pass, rol));
        return true;
    }

    public Map<String, ArrayList<Item>> getInventario() {
        return inventario;
    }

    public void aumentarStock(String categoria, int index, int cantidad) {
        inventario.get(categoria).get(index).aumentarStock(cantidad);
    }

    public void agregarProducto(String categoria, String nombre, double precio) {
        inventario.get(categoria).add(new Item(nombre, precio));
    }

    public void eliminarProducto(String categoria, int index) {
        inventario.get(categoria).remove(index);
    }
}