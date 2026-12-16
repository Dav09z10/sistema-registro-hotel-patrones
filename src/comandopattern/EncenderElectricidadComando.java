/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package comandopattern;
import observerpattern.Habitacion;
/**
 *
 * @author ticor
 */
public class EncenderElectricidadComando implements IComando { 
    @Override
    public void ejecutar(Habitacion habitacion) {
        habitacion.getSistemaElectrico().encender();
    }
}