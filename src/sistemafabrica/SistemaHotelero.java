/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemafabrica;

import observerpattern.Habitacion;
import observerpattern.GestorConfiguracionAutomatica;
import java.util.HashMap;
import java.util.Map;

public class SistemaHotelero {
    private Map<Integer, Habitacion> habitaciones;
    private GestorConfiguracionAutomatica gestorAutomatizacion;
    
    public SistemaHotelero() {
        this.habitaciones = new HashMap<>();
        FabricaConfiguracionHotelera fabrica = new FabricaConfiguracionHotelera();
        this.gestorAutomatizacion = fabrica.crearGestorConfiguracion();
    }
    
    public void agregarHabitacion(Habitacion habitacion) {
        habitaciones.put(habitacion.getNumero(), habitacion);
        habitacion.agregarObservador(gestorAutomatizacion);
    }
    
    public Habitacion getHabitacion(int numero) {
        return habitaciones.get(numero);
    }
    
    public void realizarCheckIn(int numeroHabitacion) {
        Habitacion habitacion = habitaciones.get(numeroHabitacion);
        if (habitacion != null && habitacion.getEstado() == EstadoHabitacion.DISPONIBLE) {
            habitacion.checkIn();
        } else {
            System.out.println("ERROR: Habitacion " + numeroHabitacion + " no disponible");
        }
    }
    
    public void realizarCheckOut(int numeroHabitacion) {
        Habitacion habitacion = habitaciones.get(numeroHabitacion);
        if (habitacion != null && habitacion.getEstado() == EstadoHabitacion.OCUPADA) {
            habitacion.checkOut();
        } else {
            System.out.println("ERROR: Habitacion " + numeroHabitacion + " no esta ocupada");
        }
    }
    
    public void configurarAutomatizacion(GestorConfiguracionAutomatica gestor) {
        this.gestorAutomatizacion = gestor;
        for (Habitacion habitacion : habitaciones.values()) {
            habitacion.agregarObservador(gestor);
        }
    }
}