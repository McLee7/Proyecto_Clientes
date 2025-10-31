package org.example.app;

import org.example.manager.ClienteManager;
import org.example.entity.Cliente;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final ClienteManager manager = new ClienteManager();

    public static void main(String[] args) {
        int opcion;


        // Estructura del menú (bucle principal)
        do {
            System.out.println("\n--- APP GESTIÓN DE CLIENTES ---");
            System.out.println("1. Añadir cliente");
            System.out.println("2. Mostrar clientes");
            System.out.println("3. Actualizar cliente");
            System.out.println("4. Borrar cliente");
            System.out.println("5. Buscar por ciudad");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> anadirCliente();
                case 2 -> mostrarClientes();
                case 3 -> actualizarCliente();
                case 4 ->borrarCliente();
                case 5 ->buscarPorCiudad();
            }
        } while (opcion != 0);
    }

    // Metodo añadir un cliente
    private static void anadirCliente() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Apellidos: ");
        String apellidos = sc.nextLine();
        System.out.print("Sexo: ");
        String sexo = sc.nextLine();
        System.out.print("Ciudad: ");
        String ciudad = sc.nextLine();
        System.out.print("Fecha de nacimiento (DD-MM-AAAA): ");
        LocalDate fecha = LocalDate.parse(sc.nextLine());
        System.out.print("Teléfono: ");
        String telefono = sc.nextLine();
        System.out.print("Correo: ");
        String correo = sc.nextLine();

        // Llamar al manager para añadir el cliente a la base de datos
        manager.anadir(new Cliente(nombre, apellidos, sexo, ciudad, fecha, telefono, correo));
        System.out.println("Cliente añadido correctamente.");

    }

    // Metodo para mostrar todos los clientes
    private static void mostrarClientes() {
        List<Cliente> lista = manager.listar();
        lista.forEach(c -> System.out.println(c.getId() + " - "+ c.getNombre() + " " + c.getApellidos()));
    }

    // Metodo para actualizar un cliente existente
    private static void actualizarCliente() {
        System.out.print("ID del cliente: ");
        int id = sc.nextInt();
        sc.nextLine();

        Cliente cliente = manager.buscarPorId(id);
        if (cliente == null) {
            System.out.println("Cliente no encontrado. ");
            return;
        }

        // Pedir nuevos valores para todos los campos
        System.out.print("Nuevo nombre: ");
        cliente.setNombre(sc.nextLine());

        System.out.print("Nuevos apellidos: ");
        cliente.setApellidos(sc.nextLine());

        System.out.print("Nuevo sexo (M/F): ");
        cliente.setSexo(sc.nextLine());

        System.out.print("Nueva ciudad: ");
        cliente.setCiudad(sc.nextLine());

        System.out.print("Nueva fecha de nacimiento (DD-MM-AAAA): ");
        cliente.setFechaNacimiento(LocalDate.parse(sc.nextLine()));

        System.out.print("Nuevo teléfono: ");
        cliente.setTelefono(sc.nextLine());

        System.out.print("Nuevo correo: ");
        cliente.setCorreo(sc.nextLine());

        manager.actualizar(cliente);
        System.out.println("Cliente actualizado correctamente.");
    }

    // Metodo para borrar un cliente
    private static void borrarCliente() {
        System.out.print("ID del cliente: ");
        int id = sc.nextInt();
        manager.borrar(id);
        System.out.println("Cliente borrado.");
    }

    // Metodo para buscar clientes por ciudad
    private static void buscarPorCiudad() {
        System.out.print("Ciudad: ");
        String ciudad = sc.nextLine();
        List<Cliente> lista = manager.buscarPorCiudad(ciudad);
        lista.forEach(c -> System.out.println(c.getNombre() + " " + c.getApellidos()));
    }
}