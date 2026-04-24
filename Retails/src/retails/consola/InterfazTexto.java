package retails.consola;

import retails.dominio.*;
import retails.logica.GestorTienda;

import java.util.*;

public class InterfazTexto {

    private GestorTienda core;
    private Scanner sc = new Scanner(System.in);

    public InterfazTexto(GestorTienda core) {
        this.core = core;
    }

    public void arrancar() {
        while (true) {
            System.out.println("\n1. Login");
            System.out.println("2. Registro");

            int op = sc.nextInt(); sc.nextLine();

            if (op == 1) login();
            else registro();
        }
    }

    private void login() {
        System.out.print("Usuario: ");
        String u = sc.nextLine();

        System.out.print("Clave: ");
        String p = sc.nextLine();

        Persona user = core.login(u, p);

        if (user == null) {
            System.out.println("Credenciales incorrectas");
            return;
        }

        if (user.getRol() == Rol.ADMINISTRADOR) {
            menuAdmin();
        } else {
            menuUsuario(user);
        }
    }

    private void registro() {

        System.out.print("Usuario: ");
        String u = sc.nextLine();

        System.out.print("Clave: ");
        String p = sc.nextLine();

        System.out.println("Rol: 1.Usuario  2.Administrador");
        int rol = sc.nextInt(); sc.nextLine();

        String claveAdmin = "";

        if (rol == 2) {
            System.out.print("Clave especial admin: ");
            claveAdmin = sc.nextLine();
        }

        boolean creado = core.registrar(u, p, rol, claveAdmin);

        if (!creado) {
            System.out.println("Error en registro (clave admin incorrecta o usuario existente)");
        } else {
            System.out.println("Registro exitoso");
        }
    }

    private void menuUsuario(Persona p) {

        BolsaCompras bolsa = new BolsaCompras();

        while (true) {

            System.out.println("\n1. Comprar");
            System.out.println("2. Ver carrito");
            System.out.println("3. Agregar dirección");

            if (!bolsa.sinContenido()) System.out.println("4. Finalizar compra");

            System.out.println("0. Salir");

            int op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1 -> comprar(bolsa);
                case 2 -> bolsa.imprimir();
                case 3 -> {
                    System.out.print("Dirección: ");
                    p.definirDireccion(sc.nextLine());
                }
                case 4 -> {
                    if (p.getDireccionEntrega() == null) {
                        System.out.println("Debe agregar dirección");
                    } else {
                        bolsa.imprimir();
                        System.out.println("Compra realizada");
                        return;
                    }
                }
                case 0 -> { return; }
            }
        }
    }

    private void comprar(BolsaCompras bolsa) {

        Map<String, ArrayList<Item>> inv = core.getInventario();
        List<String> cats = new ArrayList<>(inv.keySet());

        for (int i = 0; i < cats.size(); i++)
            System.out.println((i+1)+". "+cats.get(i));

        int c = sc.nextInt(); sc.nextLine();

        String cat = cats.get(c-1);
        ArrayList<Item> lista = inv.get(cat);

        for (int i = 0; i < lista.size(); i++)
            System.out.println((i+1)+". "+lista.get(i));

        int p = sc.nextInt(); sc.nextLine();

        Item it = lista.get(p-1);

        if (it.getStock() == 0) {
            System.out.println("Producto sin stock. Espere reposición.");
            return;
        }

        it.reducirStock();
        bolsa.meter(it);

        if (it.getStock() == 0) {
            System.out.println("Producto agotado.");
        }
    }

    private void menuAdmin() {

        while (true) {

            System.out.println("\n1. Reponer stock");
            System.out.println("2. Agregar producto");
            System.out.println("3. Eliminar producto");
            System.out.println("0. Salir");

            int op = sc.nextInt(); sc.nextLine();

            if (op == 0) return;

            Map<String, ArrayList<Item>> inv = core.getInventario();
            List<String> cats = new ArrayList<>(inv.keySet());

            for (int i = 0; i < cats.size(); i++)
                System.out.println((i+1)+". "+cats.get(i));

            int c = sc.nextInt(); sc.nextLine();

            String cat = cats.get(c-1);
            ArrayList<Item> lista = inv.get(cat);

            for (int i = 0; i < lista.size(); i++)
                System.out.println((i+1)+". "+lista.get(i));

            if (op == 1) {
                int p = sc.nextInt(); sc.nextLine();
                System.out.print("Cantidad: ");
                int cant = sc.nextInt(); sc.nextLine();
                core.aumentarStock(cat, p-1, cant);
            }

            if (op == 2) {
                System.out.print("Nombre: ");
                String n = sc.nextLine();
                System.out.print("Precio: ");
                double pr = sc.nextDouble(); sc.nextLine();
                core.agregarProducto(cat, n, pr);
            }

            if (op == 3) {
                int p = sc.nextInt(); sc.nextLine();
                core.eliminarProducto(cat, p-1);
            }
        }
    }
}