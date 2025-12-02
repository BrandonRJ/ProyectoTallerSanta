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
import Modelo.Nino;
import java.util.List;
import java.util.Optional;

public class GestorNinos {

    private static final String FILE_PATH = "ninos.json";                 // Archivo de almacenamiento
    private static final TypeToken<List<Nino>> TYPE_TOKEN = new TypeToken<List<Nino>>(){}; // Tipo para Gson

    // Carga todos los niños desde el archivo
    public static List<Nino> cargar() {
        return BaseGestor.cargar(FILE_PATH, TYPE_TOKEN);
    }

    // Guarda la lista de niños en el archivo
    private static void guardar(List<Nino> ninos) {
        BaseGestor.guardar(ninos, FILE_PATH);
    }

    //    CRUD Básico 

    // Busca un niño por su ID
    public static Nino buscarNino(String identificacion) {
        return cargar().stream()
                     .filter(n -> n.getIdentificacion().equals(identificacion))
                     .findFirst()
                     .orElse(null);
    }

    // Agrega un nuevo niño
    public static void agregarNino(Nino nuevo) {
        List<Nino> ninos = cargar();
        ninos.add(nuevo); // Se asume que el ID ya fue validado
        guardar(ninos);
    }

    // Edita los datos de un niño existente
    public static boolean editarNino(String id, String nombre, int edad, String ciudad, String direccion) {
        List<Nino> ninos = cargar();
        Optional<Nino> ninoOpt = ninos.stream()
                                     .filter(n -> n.getIdentificacion().equals(id))
                                     .findFirst();
        if (ninoOpt.isPresent()) {
            Nino n = ninoOpt.get();
            n.setNombreCompleto(nombre);
            n.setEdad(edad);
            n.setCiudad(ciudad);
            n.setDireccion(direccion);
            guardar(ninos);
            return true;
        }
        return false;
    }

    // Elimina un niño por su ID
    public static boolean eliminarNino(String id) {
        List<Nino> ninos = cargar();
        boolean eliminado = ninos.removeIf(n -> n.getIdentificacion().equals(id));
        if (eliminado) guardar(ninos); // Guarda cambios si se eliminó
        return eliminado;
    }
}