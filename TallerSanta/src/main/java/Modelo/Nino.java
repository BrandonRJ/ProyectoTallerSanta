/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Brandon
 */

/**
 * Representa un niño con información básica.
 */
public class Nino {

    private String identificacion;   // ID único del niño
    private String nombreCompleto;   // Nombre completo
    private int edad;                // Edad en años
    private String ciudad;           // Ciudad de residencia
    private String direccion;        // Dirección del domicilio

    public Nino(String identificacion, String nombreCompleto, int edad, 
                String ciudad, String direccion) {
        this.identificacion = identificacion;
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
        this.ciudad = ciudad;
        this.direccion = direccion;
    }

    // Getters
    public String getIdentificacion() { return identificacion; }
    public String getNombreCompleto() { return nombreCompleto; }
    public int getEdad() { return edad; }
    public String getCiudad() { return ciudad; }
    public String getDireccion() { return direccion; }

    // Setters
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public void setEdad(int edad) { this.edad = edad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    @Override
public String toString() {
     // Construye una representación en texto del objeto Niño
    return "ID: " + identificacion +" , Nombre: " + nombreCompleto +" , Edad: " + edad +
           " , Ciudad: " + ciudad;
    }
}
    
