/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispositivos;

/**
 *
 * @author ticor
 */
public class SistemaElectrico {
    private boolean encendido;
    private int numeroHabitacion;
    
    public SistemaElectrico(int numeroHabitacion) {
        this.numeroHabitacion = numeroHabitacion;
        this.encendido = false;
    }
    
    public void encender() {
        this.encendido = true;
        System.out.println("Electricidad habitacion " + numeroHabitacion + " ENCENDIDA");
    }
    
    public void apagar() {
        this.encendido = false;
        System.out.println("Electricidad habitacion " + numeroHabitacion + " APAGADA");
    }
    
    public boolean isEncendido() {
        return encendido;
    }
}