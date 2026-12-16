/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observerpattern;
import dispositivos.Telefono;
import dispositivos.Termostato;
import dispositivos.SistemaElectrico;
import dispositivos.Reloj;
import sistemafabrica.EstadoHabitacion;
import java.util.ArrayList;
import java.util.List;

public class Habitacion {
    private int numero;
    private EstadoHabitacion estado;
    private Telefono telefono;
    private Termostato termostato;
    private SistemaElectrico sistemaElectrico;
    private Reloj reloj;
    private List<IObservador> observadores;

    public Habitacion(int numero) {
        this.numero = numero;
        this.estado = EstadoHabitacion.DISPONIBLE;
        this.telefono = new Telefono(numero);
        this.termostato = new Termostato(numero);
        this.sistemaElectrico = new SistemaElectrico(numero);
        this.reloj = new Reloj(numero);
        this.observadores = new ArrayList<>();
    }

    public void agregarObservador(IObservador observador) {
        observadores.add(observador);
    }

    public void eliminarObservador(IObservador observador) {
        observadores.remove(observador);
    }

    public void notificarObservadores(String evento) {
        for (IObservador observador : observadores) {
            observador.actualizar(evento, this);
        }
    }

    public void checkIn() {
        this.estado = EstadoHabitacion.OCUPADA;
        System.out.println("\n=== CHECK-IN HABITACION " + numero + " ===");
        notificarObservadores("CHECK-IN");
    }

    public void checkOut() {
        this.estado = EstadoHabitacion.DISPONIBLE;
        System.out.println("\n=== CHECK-OUT HABITACION " + numero + " ===");
        notificarObservadores("CHECK-OUT");
    }

    public int getNumero() {
        return numero;
    }

    public EstadoHabitacion getEstado() {
        return estado;
    }

    public Telefono getTelefono() {
        return telefono;
    }

    public Termostato getTermostato() {
        return termostato;
    }

    public SistemaElectrico getSistemaElectrico() {
        return sistemaElectrico;
    }

    public Reloj getReloj() {
        return reloj;
    }
}