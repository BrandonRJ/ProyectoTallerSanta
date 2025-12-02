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
import Modelo.Regalo;
import java.util.List;
import java.util.Optional;
import java.io.FileWriter;
import java.io.IOException;

public class GestorRegalos {

    private static final String FILE_PATH = "regalos.json";               // Archivo de almacenamiento
    private static final TypeToken<List<Regalo>> TYPE_TOKEN = new TypeToken<List<Regalo>>(){}; // Tipo JSON

    // Carga todos los regalos desde el archivo
    public static List<Regalo> cargar() {
        return BaseGestor.cargar(FILE_PATH, TYPE_TOKEN);
    }

    // Guarda la lista de regalos en el archivo
    private static void guardar(List<Regalo> regalos) {
        BaseGestor.guardar(regalos, FILE_PATH);
    }

    //  CRUD Básico 

    // Busca un regalo por su código
    public static Regalo buscarRegalo(int codigo) {
        return cargar().stream()
                     .filter(r -> r.getCodigo() == codigo)
                     .findFirst()
                     .orElse(null);
    }

    // Agrega un nuevo regalo (si no existe el código)
    public static void agregarRegalo(Regalo nuevo) {
        List<Regalo> regalos = cargar();
        if (regalos.stream().noneMatch(r -> r.getCodigo() == nuevo.getCodigo())) {
            regalos.add(nuevo);
            guardar(regalos);
        }
    }

    // Edita los datos de un regalo existente
    public static boolean editarRegalo(int codigo, String nombre, String descripcion, String marca) {
        List<Regalo> regalos = cargar();
        Optional<Regalo> regaloOpt = regalos.stream().filter(r -> r.getCodigo() == codigo).findFirst();
        if (regaloOpt.isPresent()) {
            Regalo r = regaloOpt.get();
            r.setNombre(nombre);
            r.setDescripcion(descripcion);
            r.setMarca(marca);
            guardar(regalos);
            return true;
        }
        return false;
    }

    // Elimina un regalo por código
    public static boolean eliminarRegalo(int codigo) {
        List<Regalo> regalos = cargar();
        boolean eliminado = regalos.removeIf(r -> r.getCodigo() == codigo);
        if (eliminado) guardar(regalos);
        return eliminado;
    }

    //    Lógica Crítica (Inventario)

    // Descuenta 1 unidad del inventario si hay stock
    public static boolean descontarInventario(int codigo) {
        List<Regalo> regalos = cargar();
        Optional<Regalo> regaloOpt = regalos.stream().filter(r -> r.getCodigo() == codigo).findFirst();
        if (regaloOpt.isPresent()) {
            Regalo r = regaloOpt.get();
            int stock = r.getCantidadDisponible();
            if (stock > 0) {
                r.setCantidadDisponible(stock - 1);
                guardar(regalos);
                return true;
            }
        }
        return false;
    }

    // Aumenta el inventario de un regalo
    public static boolean reabastecerInventario(int codigo, int cantidad) {
        List<Regalo> regalos = cargar();
        Optional<Regalo> regaloOpt = regalos.stream().filter(r -> r.getCodigo() == codigo).findFirst();
        if (regaloOpt.isPresent() && cantidad > 0) {
            Regalo r = regaloOpt.get();
            r.setCantidadDisponible(r.getCantidadDisponible() + cantidad);
            guardar(regalos);
            return true;
        }
        return false;
    }

    //    Lógica de Reporte

    // Genera un reporte de regalos filtrados por marca
    public static void generarReportePorMarca(String marca, List<Regalo> regalos) {
        String fileName = "Reporte_" + marca.replace(" ", "_") + ".txt";
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("--- REGALOS DE MARCA: " + marca.toUpperCase() + " ---\n");
            
            regalos.stream()
                .filter(r -> r.getMarca().equalsIgnoreCase(marca))
                .forEach(r -> {
                    try {
                        writer.write(r.toString() + "\n");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
            System.out.println(" Reporte guardado en: " + fileName);

        } catch (IOException e) {
            System.err.println(" Error al escribir el archivo de reporte: " + e.getMessage());
        }
    }
}