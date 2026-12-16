/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispositivos;

/**
 *
 * @author ticor
 */
public class Termostato {
    private int temperaturaActual;
    private int numeroHabitacion;
    
    public Termostato(int numeroHabitacion) {
        this.numeroHabitacion = numeroHabitacion;
        this.temperaturaActual = 18;
    }
    
    public void configurarTemperatura(int grados) {
        this.temperaturaActual = grados;
        System.out.println("Termostato habitacion " + numeroHabitacion + 
                         " configurado a " + grados + " grados C");
    }
    
    public int getTemperatura() {
        return temperaturaActual;
    }
}