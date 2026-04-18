package com.ventamoviles.venta.telefonos;

import com.ventamoviles.dao.TelefonoDAO;
import com.ventamoviles.model.Telefono;
import com.ventamoviles.util.HibernateUtil;
import java.util.List;
import java.util.Scanner;

public class VentaTelefonos {

    static TelefonoDAO dao = new TelefonoDAO();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n");
            System.out.println("   SISTEMA DE VENTA DE TELÉFONOS     ");
            System.out.println("");
            System.out.println("  1. Listar todos los teléfonos       ");
            System.out.println("  2. Agregar nuevo teléfono           ");
            System.out.println("  3. Actualizar teléfono              ");
            System.out.println("  4. Eliminar teléfono                ");
            System.out.println("  0. Salir                            ");
            System.out.println("");
            System.out.print("  Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> listar();
                case 2 -> agregar();
                case 3 -> actualizar();
                case 4 -> eliminar();
                case 0 -> System.out.println("\n¡Hasta luego!");
                default -> System.out.println("\n✘ Opción no válida.");
            }

        } while (opcion != 0);

        HibernateUtil.shutdown();
    }

    static void listar() {
        List<Telefono> lista = dao.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("\nNo hay teléfonos registrados.");
            return;
        }
        System.out.println("\n+------+----------------------+--------------+----------+-------+");
        System.out.println("| ID   | Modelo               | Marca        | Precio   | Stock |");
        System.out.println("+------+----------------------+--------------+----------+-------+");
        for (Telefono t : lista) {
            System.out.println(t);
        }
        System.out.println("+------+----------------------+--------------+----------+-------+");
    }

    static void agregar() {
        System.out.println("\n── Nuevo Teléfono ──");
        System.out.print("Modelo : "); String modelo = sc.nextLine();
        System.out.print("Marca  : "); String marca  = sc.nextLine();
        System.out.print("Precio : "); double precio = sc.nextDouble();
        System.out.print("Stock  : "); int stock     = sc.nextInt();
        sc.nextLine();
        dao.guardar(new Telefono(modelo, marca, precio, stock));
    }

    static void actualizar() {
        listar();
        System.out.print("\nIngrese el ID del teléfono a actualizar: ");
        int id = sc.nextInt(); sc.nextLine();

        Telefono t = dao.buscarPorId(id);
        if (t == null) {
            System.out.println("✘ Teléfono no encontrado.");
            return;
        }

        System.out.print("Nuevo modelo [" + t.getModelo() + "]: ");
        String modelo = sc.nextLine();
        if (!modelo.isBlank()) t.setModelo(modelo);

        System.out.print("Nueva marca  [" + t.getMarca() + "]: ");
        String marca = sc.nextLine();
        if (!marca.isBlank()) t.setMarca(marca);

        System.out.print("Nuevo precio [" + t.getPrecio() + "]: ");
        String precioStr = sc.nextLine();
        if (!precioStr.isBlank()) t.setPrecio(Double.parseDouble(precioStr));

        System.out.print("Nuevo stock  [" + t.getStock() + "]: ");
        String stockStr = sc.nextLine();
        if (!stockStr.isBlank()) t.setStock(Integer.parseInt(stockStr));

        dao.actualizar(t);
    }

    static void eliminar() {
        listar();
        System.out.print("\nIngrese el ID del teléfono a eliminar: ");
        int id = sc.nextInt(); sc.nextLine();
        dao.eliminar(id);
    }
}