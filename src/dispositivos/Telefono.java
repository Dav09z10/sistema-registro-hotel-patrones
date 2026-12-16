/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispositivos;

/**
 *
 * @author ticor
 */
public class Telefono {
    private boolean activo;
    private int numeroHabitacion;
    
    public Telefono(int numeroHabitacion) {
        this.numeroHabitacion = numeroHabitacion;
        this.activo = false;
    }
    
    public void activar() {
        this.activo = true;
        System.out.println("Telefono habitacion " + numeroHabitacion + " ACTIVADO");
    }
    
    public void desactivar() {
        this.activo = false;
        System.out.println("Telefono habitacion " + numeroHabitacion + " DESACTIVADO");
    }
    
    public boolean isActivo() {
        return activo;
    }
}