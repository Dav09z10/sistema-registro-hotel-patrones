/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemafabrica;

import comandopattern.*;
import observerpattern.GestorConfiguracionAutomatica;
import observerpattern.Habitacion;
import java.util.ArrayList;
import java.util.List;

public class FabricaConfiguracionHotelera {

    public GestorConfiguracionAutomatica crearGestorConfiguracion() {
        GestorConfiguracionAutomatica gestor = new GestorConfiguracionAutomatica();

        List<IComando> comandosCheckIn = crearComandosCheckIn();
        List<IComando> comandosCheckOut = crearComandosCheckOut();

        for (IComando comando : comandosCheckIn) {
            gestor.agregarComandoCheckIn(comando);
        }

        for (IComando comando : comandosCheckOut) {
            gestor.agregarComandoCheckOut(comando);
        }

        return gestor;
    }

    private List<IComando> crearComandosCheckIn() {
        List<IComando> comandos = new ArrayList<>();
        comandos.add(new HabilitarTelefonoComando());
        comandos.add(new ConfigurarTermostato21CComando());
        comandos.add(new EncenderElectricidadComando());
        comandos.add(new SincronizarRelojComando());
        return comandos;
    }

    private List<IComando> crearComandosCheckOut() {
        List<IComando> comandos = new ArrayList<>();
        comandos.add(new DesactivarTelefonoComando());
        comandos.add(new ConfigurarTermostatoEstandarComando());
        comandos.add(new ApagarElectricidadComando());

        comandos.add(new SincronizarRelojComando());
        return comandos;
    }

    public Habitacion crearHabitacionCompleta(int numero) {
        return new Habitacion(numero);
    }
}