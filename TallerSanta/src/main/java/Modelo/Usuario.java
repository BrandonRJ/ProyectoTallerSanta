/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
/**
 *
 * @author Brandon
 */

public class Usuario {
    private int id;           // ID único del usuario
    private String nombre;    // Nombre del usuario
    private String password;  // Contraseña del usuario

    // Constructor
    public Usuario(int id, String nombre, String password) {
        this.id = id;
        this.nombre = nombre;
        this.password = password;
    }

    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getPassword() { return password; }
}