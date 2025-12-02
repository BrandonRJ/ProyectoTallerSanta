/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestor;

/**
 *
 * @author Brandon
 */
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BaseGestor {
    private static final Gson gson = new Gson();  // Instancia única de Gson para JSON

    
     //Carga una lista de objetos desde un archivo JSON.
    
    public static <T> List<T> cargar(String path, TypeToken<List<T>> typeToken) {
        try (Reader reader = new FileReader(path)) {
            List<T> lista = gson.fromJson(reader, typeToken.getType());
            return lista != null ? lista : new ArrayList<>(); // Retorna lista vacía si es null
        } catch (IOException e) {
            return new ArrayList<>(); // Retorna lista vacía si hay error
        }
    }

    
     // Guarda una lista de objetos en un archivo JSON.
    
    public static <T> void guardar(List<T> lista, String path) {
        try (Writer writer = new FileWriter(path)) {
            gson.toJson(lista, writer); // Convierte la lista a JSON y la escribe en el archivo
        } catch (IOException e) {
            System.err.println("Error guardando datos en " + path + ": " + e.getMessage());
        }
    }
}