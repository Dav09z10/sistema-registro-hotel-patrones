/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemafabrica;
import observerpattern.Habitacion;

public class Recepcion {
    private SistemaHotelero sistema;
    
    public Recepcion() {
        this.sistema = new SistemaHotelero();
        inicializarHabitaciones();
    }
    
    private void inicializarHabitaciones() {
        FabricaConfiguracionHotelera fabrica = new FabricaConfiguracionHotelera();
        
        for (int i = 101; i <= 105; i++) {
            Habitacion habitacion = fabrica.crearHabitacionCompleta(i);
            sistema.agregarHabitacion(habitacion);
        }
    }
    
    public void realizarCheckIn(int numeroHabitacion) {
        sistema.realizarCheckIn(numeroHabitacion);
    }
    
    public void realizarCheckOut(int numeroHabitacion) {
        sistema.realizarCheckOut(numeroHabitacion);
    }
    
    public static void main(String[] args) {
        System.out.println("   SISTEMA DE REGISTRO HOTELERO");    
        Recepcion recepcion = new Recepcion();     
        recepcion.realizarCheckIn(101);
        System.out.println("\n-------------------------------------------------\n");
        
        recepcion.realizarCheckIn(102);
        System.out.println("\n-------------------------------------------------\n");
        
         recepcion.realizarCheckIn(101);
         System.out.println("\n-------------------------------------------------\n");    
         
        recepcion.realizarCheckOut(101);
        System.out.println("\n-------------------------------------------------\n");
        
        recepcion.realizarCheckOut(102);
    }
}

