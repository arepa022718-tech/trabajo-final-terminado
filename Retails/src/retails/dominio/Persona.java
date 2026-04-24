package retails.dominio;

public class Persona {

    private String nombre;
    private String clave;
    private String direccionEntrega;
    private Rol rol;

    public Persona(String nombre, String clave, Rol rol) {
        this.nombre = nombre;
        this.clave = clave;
        this.rol = rol;
    }

    public String getNombre() {
        return nombre;
    }

    public String getClave() {
        return clave;
    }

    public Rol getRol() {
        return rol;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public void definirDireccion(String direccion) {
        this.direccionEntrega = direccion;
    }
}