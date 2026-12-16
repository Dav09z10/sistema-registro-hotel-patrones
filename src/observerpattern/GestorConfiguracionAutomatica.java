/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observerpattern;
import comandopattern.IComando;
import java.util.ArrayList;
import java.util.List;

public class GestorConfiguracionAutomatica implements IObservador {
    private List<IComando> comandosCheckIn;
    private List<IComando> comandosCheckOut;
    
    public GestorConfiguracionAutomatica() {
        this.comandosCheckIn = new ArrayList<>();
        this.comandosCheckOut = new ArrayList<>();
    }
    
    public void agregarComandoCheckIn(IComando comando) {
        comandosCheckIn.add(comando);
    }
    
    public void agregarComandoCheckOut(IComando comando) {
        comandosCheckOut.add(comando);
    }
    
    @Override
    public void actualizar(String evento, Habitacion habitacion) {
        if (evento.equals("CHECK-IN")) {
            ejecutarComandos(comandosCheckIn, habitacion);
        } else if (evento.equals("CHECK-OUT")) {
            ejecutarComandos(comandosCheckOut, habitacion);
        }
    }
    
    private void ejecutarComandos(List<IComando> comandos, Habitacion habitacion) {
        for (IComando comando : comandos) {
            comando.ejecutar(habitacion);
        }
    }
}