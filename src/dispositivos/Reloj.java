/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispositivos;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Reloj {
    private final int numeroHabitacion;
    private String zonaHoraria;

    private static final DateTimeFormatter FECHA_FMT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Reloj(int numeroHabitacion) {
        this(numeroHabitacion, ZoneId.systemDefault().getId());
    }

    public Reloj(int numeroHabitacion, String zonaHoraria) {
        this.numeroHabitacion = numeroHabitacion;
        this.zonaHoraria = zonaHoraria;
    }

    public void sincronizar() {
        ZonedDateTime ahora = ZonedDateTime.now(ZoneId.of(zonaHoraria));

        int hour24 = ahora.getHour();
        int hour12 = hour24 % 12 == 0 ? 12 : hour24 % 12;
        int minutes = ahora.getMinute();
        String ampm = (hour24 < 12) ? "a. m." : "p. m.";

        String hora = String.format("%d:%02d %s", hour12, minutes, ampm);
        String fecha = FECHA_FMT.format(ahora);

        System.out.println("Reloj de la habitacion " + numeroHabitacion + " sincronizado a " + hora + " " + fecha);
    }

    public String getZonaHoraria() { return zonaHoraria; }
    public void setZonaHoraria(String zonaHoraria) { this.zonaHoraria = zonaHoraria; }
}