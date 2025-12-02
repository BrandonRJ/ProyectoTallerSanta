/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestor;

/**
 *
 * @author Brandon
 */
import com.google.gson.reflect.TypeToken;
import Modelo.Asignacion;
import Modelo.Regalo;
import Modelo.Nino;
import java.util.List;
import java.util.stream.Collectors;

public class GestorAsignaciones {

    private static final String FILE_PATH = "asignaciones.json";  // Archivo de almacenamiento
    private static final TypeToken<List<Asignacion>> TYPE_TOKEN = new TypeToken<List<Asignacion>>(){}; // Tipo para Gson

    // Carga todas las asignaciones desde el archivo
    public static List<Asignacion> cargar() {
        return BaseGestor.cargar(FILE_PATH, TYPE_TOKEN);
    }

    // Guarda las asignaciones en el archivo
    private static void guardar(List<Asignacion> asignaciones) {
        BaseGestor.guardar(asignaciones, FILE_PATH);
    }

    //  Lógica Crítica de Asignación 

    // Verifica si un niño ya tiene asignación
    public static boolean tieneAsignacion(String ninoId) {
        return cargar().stream()
                     .anyMatch(a -> a.getNinoId().equals(ninoId));
    }

    // Busca la asignación de un niño específico
    public static Asignacion buscarAsignacionPorNino(String ninoId) {
        return cargar().stream()
                     .filter(a -> a.getNinoId().equals(ninoId))
                     .findFirst()
                     .orElse(null);
    }

    // Asigna un regalo a un niño
    public static boolean asignarRegalo(String ninoId, int regaloCodigo) {
        Regalo regalo = GestorRegalos.buscarRegalo(regaloCodigo);
        Nino nino = GestorNinos.buscarNino(ninoId);

        // Validaciones
        if (nino == null || regalo == null) {
            System.out.println(" Error: Niño o Regalo no encontrado.");
            return false;
        }
        if (tieneAsignacion(ninoId)) {
            System.out.println(" El niño ya tiene asignado un regalo.");
            return false;
        }
        if (regalo.getCantidadDisponible() <= 0) {
            System.out.println(" No permitir asignaciones si la cantidad disponible es cero.");
            return false;
        }

        // Ejecutar la asignación y descontar inventario
        if (GestorRegalos.descontarInventario(regaloCodigo)) {
            List<Asignacion> asignaciones = cargar();
            asignaciones.add(new Asignacion(ninoId, regaloCodigo));
            guardar(asignaciones);
            System.out.println(" Regalo asignado y stock descontado.");
            return true;
        }
        return false;
    }

    // Desasigna un regalo de un niño (opcional para CRUD completo)
    public static boolean desasignarRegalo(String ninoId, int regaloCodigo) {
        List<Asignacion> asignaciones = cargar();
        boolean desasignado = asignaciones.removeIf(a -> a.getNinoId().equals(ninoId));
        if (desasignado) guardar(asignaciones);  // Guarda cambios
        return desasignado;
    }

    //  Detalle de asignaciones 
    public static List<String> obtenerDetalleAsignaciones() {
        return cargar().stream()
            .map(a -> {
                Nino n = GestorNinos.buscarNino(a.getNinoId());
                Regalo r = GestorRegalos.buscarRegalo(a.getRegaloCodigo());
                String ninoInfo = n != null ? n.getNombreCompleto() + " (" + n.getIdentificacion() + ")" : "Niño Desconocido";
                String regaloInfo = r != null ? r.getNombre() + " (" + r.getCodigo() + ")" : "Regalo Desconocido";
                return "Niño: " + ninoInfo + " | Recibió: " + regaloInfo;
            })
            .collect(Collectors.toList());
    }

    //    Niños sin regalo 
    public static List<Nino> obtenerNinosSinRegalo() {
        return GestorNinos.cargar().stream()
            .filter(n -> !tieneAsignacion(n.getIdentificacion()))
            .collect(Collectors.toList());
    }
}