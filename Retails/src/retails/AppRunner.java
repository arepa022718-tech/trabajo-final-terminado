import retails.logica.GestorTienda;
import retails.consola.InterfazTexto;

public class AppRunner {

    public static void main(String[] args) {

        GestorTienda core = new GestorTienda();
        core.cargarDatosIniciales();

        new InterfazTexto(core).arrancar();
    }
}