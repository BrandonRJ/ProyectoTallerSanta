/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Brandon
 */

public class Regalo {
    private int codigo;                 // ID único del regalo
    private String nombre;              // Nombre del regalo
    private String descripcion;         // Descripción del regalo
    private String marca;               // Marca del regalo
    private int cantidadDisponible;     // Cantidad en stock

    // Constructor
    public Regalo(int codigo, String nombre, String descripcion, String marca, int cantidadDisponible) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.marca = marca;
        this.cantidadDisponible = cantidadDisponible;
    }

    // Getters
    public int getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getMarca() { return marca; }
    public int getCantidadDisponible() { return cantidadDisponible; }

    // Setters
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setMarca(String marca) { this.marca = marca; }
    public void setCantidadDisponible(int cantidadDisponible) { this.cantidadDisponible = cantidadDisponible; }

    // Representación en texto del regalo
    @Override
    public String toString() {
        return "Producto: " + nombre + " (" + descripcion + ") - Marca: " + marca +
               " , Código: " + codigo + ", Stock: " + cantidadDisponible;
    }
}