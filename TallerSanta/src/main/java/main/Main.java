/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Brandon
 */
import java.util.Scanner;
import java.util.List;
import Modelo.*; 
import Gestor.*; 
import java.util.InputMismatchException;

// Clase principal del sistema
public class Main {
    private static final Scanner sc = new Scanner(System.in); // Scanner global
    private static Usuario usuarioActual = null;  // Usuario logueado

    public static void main(String[] args) {
        // Usar try-with-resources con sc para cerrar el scanner automáticamente
        try (Scanner s = sc) {
            System.out.println("  Bienvenido a 'El_Taller_de_Santa' ");
            if (!manejarLoginRegistro()) return; // Login/Registro
            mostrarMenuPrincipal();  // Menú principal
        }
    }

    // Manejo de login y registro
    private static boolean manejarLoginRegistro() {
        while (usuarioActual == null) {
            System.out.println("\n--- Acceso al Sistema ---");
            System.out.println("1. Ingresar\n2. Crear nuevo usuario\n3. Salir");
            System.out.print("Seleccione opción: ");
            int opcion = leerOpcion();
            sc.nextLine();
            if (opcion == 3) return false;
            if (opcion != 1 && opcion != 2) continue;

            System.out.print("Usuario: ");
            String nombre = sc.nextLine();
            System.out.print("Contraseña: ");
            String pass = sc.nextLine();

            if (opcion == 1) {  // Login
                usuarioActual = GestorUsuarios.login(nombre, pass);
                System.out.println(usuarioActual == null ? 
                    " Usuario o contraseña incorrectos." : 
                    " Ingreso exitoso. ¡Hola, " + usuarioActual.getNombre() + "!");
            } else if (opcion == 2) {  // Registro
                usuarioActual = GestorUsuarios.registrar(nombre, pass);
                System.out.println(usuarioActual == null ? 
                    " El nombre de usuario ya existe." : 
                    " Usuario registrado con éxito.");
            }
        }
        return true;
    }

    // Menú principal
    private static void mostrarMenuPrincipal() {
        while (true) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Gestión de Regalos (Inventario)\n2. Gestión de Niños (Receptores)\n3. Asignación de Regalos\n4. Reportes\n5. Cerrar Sesión y Salir");
            System.out.print("Seleccione opción: ");
            int op = leerOpcion();
            if (op == 5) {
                System.out.println(" Gracias por gestionar 'El Taller de Santa', " + usuarioActual.getNombre() + "!");
                break;
            }

            switch (op) {
                case 1 -> menuRegalos();
                case 2 -> menuNinos();
                case 3 -> menuAsignacion();
                case 4 -> menuReportes();
                default -> System.out.println("️ Opción no válida.");
            }
        }
    }

    //  GESTIÓN DE REGALOS 
    private static void menuRegalos() {
        System.out.println("\n--- GESTIÓN DE REGALOS ---");
        System.out.println("1. Ver Inventario\n2. Registrar Nuevo Regalo\n3. Editar Regalo (datos)\n4. Reabastecer Inventario\n5. Consultar Regalo por Código\n6. Eliminar Regalo\n7. Volver al Menú Principal");
        System.out.print("Opción: ");
        int op = leerOpcion();
        sc.nextLine();

        switch (op) {
            case 1 -> verInventario();
            case 2 -> registrarRegalo();
            case 3 -> editarRegalo();
            case 4 -> reabastecerRegalo();
            case 5 -> consultarRegalo();
            case 6 -> eliminarRegalo();
            case 7 -> { /* Volver */ }
            default -> System.out.println(" Opción no válida.");
        }
    }

      // Inventario existente
    private static void verInventario() {
        List<Regalo> regalos = GestorRegalos.cargar();
        System.out.println("\n--- INVENTARIO ACTUAL (" + regalos.size() + ") ---");
        if (regalos.isEmpty()) System.out.println(" Inventario vacío.");
        else regalos.forEach(System.out::println);
    }
        // Añadir regalo
    private static void registrarRegalo() {
        System.out.print("Código del Regalo (Número. Único): ");
        int codigo = leerOpcion(); sc.nextLine();
        if (GestorRegalos.buscarRegalo(codigo) != null) {
            System.out.println(" Error: Ya existe un regalo con ese código."); return;
        }

        System.out.print("Nombre: "); String nombre = sc.nextLine();
        System.out.print("Descripción: "); String descripcion = sc.nextLine();
        System.out.print("Marca: "); String marca = sc.nextLine();
        System.out.print("Cantidad Inicial: "); int cantidad = leerOpcion(); sc.nextLine();

        if (codigo > 0 && cantidad >= 0 && !nombre.trim().isEmpty()) {
            GestorRegalos.agregarRegalo(new Regalo(codigo, nombre, descripcion, marca, cantidad));
            System.out.println(" Regalo registrado: " + nombre);
        } else System.out.println(" Datos inválidos. El código debe ser positivo y la cantidad no negativa.");
    }
         // Cambiar y editar regalo
    private static void editarRegalo() {
        System.out.print("Código del regalo a editar: "); int codigo = leerOpcion(); sc.nextLine();
        Regalo r = GestorRegalos.buscarRegalo(codigo);
        if (r == null) { System.out.println(" Regalo no encontrado."); return; }

        System.out.println("Regalo actual: " + r);
        System.out.print("Nuevo Nombre (dejar vacío para mantener): "); String nombre = sc.nextLine();
        System.out.print("Nueva Descripción (dejar vacío para mantener): "); String descripcion = sc.nextLine();
        System.out.print("Nueva Marca (dejar vacío para mantener): "); String marca = sc.nextLine();

        nombre = nombre.isEmpty() ? r.getNombre() : nombre;
        descripcion = descripcion.isEmpty() ? r.getDescripcion() : descripcion;
        marca = marca.isEmpty() ? r.getMarca() : marca;

        System.out.println(GestorRegalos.editarRegalo(codigo, nombre, descripcion, marca) ? 
            " Regalo actualizado." : " No se pudo actualizar (error interno).");
    }
       // Actualizar o sumar regalos
    private static void reabastecerRegalo() {
        System.out.print("Código del regalo a reabastecer: "); int codigo = leerOpcion(); sc.nextLine();
        Regalo r = GestorRegalos.buscarRegalo(codigo);
        if (r == null) { System.out.println(" Regalo no encontrado."); return; }

        System.out.println("Stock actual de " + r.getNombre() + ": " + r.getCantidadDisponible());
        System.out.print("Cantidad a agregar: "); int cantidad = leerOpcion(); sc.nextLine();

        if (cantidad > 0) {
            if (GestorRegalos.reabastecerInventario(codigo, cantidad))
                System.out.println(" Inventario reabastecido. Nuevo stock: " + (r.getCantidadDisponible() + cantidad));
        } else System.out.println("️ La cantidad debe ser positiva.");
    }
        //Buscar regalo
    private static void consultarRegalo() {
        System.out.print("Código del regalo a consultar: "); int codigo = leerOpcion(); sc.nextLine();
        Regalo r = GestorRegalos.buscarRegalo(codigo);
        System.out.println(r != null ? "\n--- DETALLE DEL REGALO ---\n" + r : " Regalo no encontrado.");
    }
       // Quitar regalo
    private static void eliminarRegalo() {
        System.out.print("Código del regalo a eliminar: "); int codigo = leerOpcion(); sc.nextLine();
        if (GestorAsignaciones.cargar().stream().anyMatch(a -> a.getRegaloCodigo() == codigo)) {
            System.out.println(" ERROR: El regalo no se puede eliminar porque ya está asignado."); return;
        }
        System.out.println(GestorRegalos.eliminarRegalo(codigo) ? "️ Regalo eliminado." : " Regalo no encontrado.");
    }

    //  GESTIÓN DE NIÑOS 
    private static void menuNinos() {
        System.out.println("\n--- GESTIÓN DE NIÑOS ---");
        System.out.println("1. Ver Listado Completo\n2. Registrar Nuevo Niño\n3. Editar Datos del Niño\n4. Consultar Niño por ID\n5. Eliminar Niño\n6. Volver al Menú Principal");
        System.out.print("Opción: "); int op = leerOpcion(); sc.nextLine();

        switch (op) {
            case 1 -> verListadoNinos();
            case 2 -> registrarNino();
            case 3 -> editarNino();
            case 4 -> consultarNino();
            case 5 -> eliminarNino();
            case 6 -> { /* Volver */ }
            default -> System.out.println("️ Opción no válida.");
        }
    }
       // Lista de niños
    private static void verListadoNinos() {
        List<Nino> ninos = GestorNinos.cargar();
        System.out.println("\n--- NIÑOS REGISTRADOS (" + ninos.size() + ") ---");
        if (ninos.isEmpty()) System.out.println(" No hay niños registrados.");
        else ninos.forEach(System.out::println);
    }
        // Registro de niños
    private static void registrarNino() {
        System.out.print("Identificación del Niño (Única): "); String id = sc.nextLine();
        if (GestorNinos.buscarNino(id) != null) { System.out.println(" Error: Ya existe un niño con esa identificación."); return; }

        System.out.print("Nombre completo: "); String nombre = sc.nextLine();
        System.out.print("Edad: "); int edad = leerOpcion(); sc.nextLine();
        System.out.print("Ciudad: "); String ciudad = sc.nextLine();
        System.out.print("Dirección detallada: "); String direccion = sc.nextLine();

        if (edad > 0 && !id.trim().isEmpty() && !nombre.trim().isEmpty()) {
            GestorNinos.agregarNino(new Nino(id, nombre, edad, ciudad, direccion));
            System.out.println(" Niño registrado: " + nombre);
        } else System.out.println(" Datos inválidos. La edad debe ser positiva.");
    }
     // Editar niños
    private static void editarNino() {
        System.out.print("Identificación del niño a editar: "); String id = sc.nextLine();
        Nino n = GestorNinos.buscarNino(id);
        if (n == null) { System.out.println(" Niño no encontrado."); return; }

        System.out.println("Datos actuales: " + n);
        System.out.print("Nuevo Nombre completo (dejar vacío para mantener): "); String nombre = sc.nextLine();
        System.out.print("Nueva Edad (" + n.getEdad() + ", 0 para mantener): "); int edad = leerOpcion(); sc.nextLine();
        System.out.print("Nueva Ciudad (dejar vacío para mantener): "); String ciudad = sc.nextLine();
        System.out.print("Nueva Dirección (dejar vacío para mantener): "); String direccion = sc.nextLine();

        nombre = nombre.isEmpty() ? n.getNombreCompleto() : nombre;
        edad = (edad == 0) ? n.getEdad() : edad;
        ciudad = ciudad.isEmpty() ? n.getCiudad() : ciudad;
        direccion = direccion.isEmpty() ? n.getDireccion() : direccion;

        System.out.println(GestorNinos.editarNino(id, nombre, edad, ciudad, direccion) ? 
            " Niño actualizado." : " No se pudo actualizar (error interno).");
    }
        // Consultar niños
    private static void consultarNino() {
        System.out.print("Identificación del niño a consultar: "); String id = sc.nextLine();
        Nino n = GestorNinos.buscarNino(id);
        if (n != null) {
            System.out.println("\n--- DETALLE DEL NIÑO ---\n" + n + "\nDirección: " + n.getDireccion());
            Asignacion a = GestorAsignaciones.buscarAsignacionPorNino(id);
            Regalo r = (a != null) ? GestorRegalos.buscarRegalo(a.getRegaloCodigo()) : null;
            System.out.println((a != null) ? "Regalo Asignado: " + (r != null ? r.getNombre() + " (Cód: " + r.getCodigo() + ")" : "Error de Regalo") : " El niño **NO** posee asignaciones.");
        } else System.out.println(" Niño no encontrado.");
    }
        // Eliminar niños
    private static void eliminarNino() {
        System.out.print("Identificación del niño a eliminar: "); String id = sc.nextLine();
        if (GestorAsignaciones.tieneAsignacion(id)) { System.out.println(" ERROR: El niño no se puede eliminar porque tiene un regalo asignado."); return; }
        System.out.println(GestorNinos.eliminarNino(id) ? "️ Niño eliminado." : " Niño no encontrado.");
    }

    //  ASIGNACIÓN DE REGALOS
    private static void menuAsignacion() {
        System.out.println("\n--- ASIGNACIÓN DE REGALOS ---");
        System.out.println("1. Asignar Regalo a Niño\n2. Consultar Asignación por ID de Niño\n3. Volver al Menú Principal");
        System.out.print("Opción: "); int op = leerOpcion(); sc.nextLine();

        switch (op) {
            case 1 -> asignarRegaloNino();
            case 2 -> consultarAsignacionNino();
            case 3 -> { /* Volver */ }
            default -> System.out.println("️ Opción no válida.");
        }
    }
       // Asignar regalo
    private static void asignarRegaloNino() {
        System.out.print("Identificación del Niño: "); String ninoId = sc.nextLine();
        System.out.print("Código del Regalo: "); int regaloCodigo = leerOpcion(); sc.nextLine();
        GestorAsignaciones.asignarRegalo(ninoId, regaloCodigo);
    }
       // Consultar asignacion
    private static void consultarAsignacionNino() {
        System.out.print("Identificación del Niño a consultar: "); String ninoId = sc.nextLine();
        Asignacion a = GestorAsignaciones.buscarAsignacionPorNino(ninoId);
        if (a != null) {
            Regalo r = GestorRegalos.buscarRegalo(a.getRegaloCodigo());
            System.out.println("\n--- ASIGNACIÓN ENCONTRADA ---\nNiño ID: " + a.getNinoId());
            System.out.println("Regalo Asignado: " + (r != null ? r.getNombre() : "ERROR - CÓDIGO INVÁLIDO"));
        } else System.out.println(" El niño no posee asignaciones.");
    }

    //  REPORTES 
    private static void menuReportes() {
        System.out.println("\n--- GENERACIÓN DE REPORTES ---");
        System.out.println("1. Inventario actual de regalos\n2. Listado completo de niños registrados\n3. Detalle de regalos asignados a cada niño\n4. Listado de niños sin regalo asignado\n5. Mostrar regalos por marca y guardar en archivo de texto\n6. Volver al Menú Principal");
        System.out.print("Opción: "); int op = leerOpcion(); sc.nextLine();

        switch(op) {
            case 1 -> GestorRegalos.cargar().forEach(System.out::println);
            case 2 -> GestorNinos.cargar().forEach(System.out::println);
            case 3 -> GestorAsignaciones.obtenerDetalleAsignaciones().forEach(System.out::println);
            case 4 -> {
                List<Nino> sinRegalo = GestorAsignaciones.obtenerNinosSinRegalo();
                System.out.println(sinRegalo.isEmpty() ? "Todos los niños tienen un regalo asignado. ¡Hurra! 🥳" : sinRegalo);
            }
            case 5 -> {
                System.out.print("Ingrese la marca para generar el reporte: "); String marca = sc.nextLine();
                GestorRegalos.generarReportePorMarca(marca, GestorRegalos.cargar());
            }
            case 6 -> { /* Volver */ }
            default -> System.out.println("️ Opción no válida.");
        }
    }

    //  UTILIDADES 
    private static int leerOpcion() {
        try { return sc.nextInt(); }
        catch (InputMismatchException e) {
            System.out.println(" Entrada no válida. Debe ser un número."); sc.nextLine();
            return -1;
        }
    }
}