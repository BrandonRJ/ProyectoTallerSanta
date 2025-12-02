/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Brandon
 */
public class Asignacion {

    // ID del niño.
    private String ninoId;

    // Código del regalo asignado.
    private int regaloCodigo;

    // Constructor: crea una asignación con el ID del niño y el código del regalo.
    public Asignacion(String ninoId, int regaloCodigo) {
        this.ninoId = ninoId;
        this.regaloCodigo = regaloCodigo;
    }

    // Devuelve el ID del niño.
    public String getNinoId() { 
        return ninoId; 
    }

    // Devuelve el código del regalo.
    public int getRegaloCodigo() { 
        return regaloCodigo; 
    }

    // Representación en texto de la asignación.
    @Override
    public String toString() {
      return "Niño: " + ninoId + " , Regalo: " + regaloCodigo;
    }
}
    

