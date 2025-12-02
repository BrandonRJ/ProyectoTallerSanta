/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestor;
//
/**
 *
 * @author Brandon
 */
import Modelo.Usuario;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import java.util.Optional;
import java.util.Objects; 

public class GestorUsuarios {

    private static final String FILE_PATH = "usuarios.json";             // Archivo de almacenamiento
    private static final TypeToken<List<Usuario>> TYPE_TOKEN = new TypeToken<List<Usuario>>(){}; // Tipo JSON

    // Carga todos los usuarios desde el archivo
    public static List<Usuario> cargar() {
        return BaseGestor.cargar(FILE_PATH, TYPE_TOKEN);
    }

    // Guarda la lista de usuarios en el archivo
    private static void guardar(List<Usuario> usuarios) {
        BaseGestor.guardar(usuarios, FILE_PATH);
    }
    
    //  Lógica de Login/Registro

    // Verifica credenciales y devuelve el usuario si es válido
    public static Usuario login(String nombre, String password) {
        List<Usuario> usuarios = cargar();
        Optional<Usuario> usuarioEncontrado = usuarios.stream()
            .filter(Objects::nonNull) // Evita usuarios nulos
            .filter(u -> Objects.nonNull(u.getNombre()) && Objects.nonNull(u.getPassword()) &&
                         nombre.equalsIgnoreCase(u.getNombre()) &&
                         password.equals(u.getPassword()))
            .findFirst();
        return usuarioEncontrado.orElse(null);
    }

    // Registra un nuevo usuario si el nombre no existe
    public static Usuario registrar(String nombre, String password) {
        List<Usuario> usuarios = cargar();

        // Validación: no permitir nombres duplicados
        if (usuarios.stream().anyMatch(u -> Objects.nonNull(u.getNombre()) &&
                                            u.getNombre().equalsIgnoreCase(nombre))) {
            return null;
        }

        // Genera un nuevo ID incremental
        int nuevoId = usuarios.isEmpty() ? 1 : usuarios.get(usuarios.size() - 1).getId() + 1;
        Usuario nuevo = new Usuario(nuevoId, nombre, password); 
        usuarios.add(nuevo);
        guardar(usuarios);
        return nuevo;
    }
}