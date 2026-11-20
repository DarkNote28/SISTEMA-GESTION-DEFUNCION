package sistemagestordefuncion.modelo;

import java.time.LocalDate;
import java.time.LocalTime;

public class Fallecido extends Persona {

    private LocalDate fechaNacimiento;
    private LocalDate fechaFallecimiento;
    private LocalTime horaDeceso;

    public Fallecido(String dni, String nombres, String apellidos, LocalDate fechaNacimiento, LocalDate fechaFallecimiento, LocalTime horaDeceso) {
        super(dni, nombres, apellidos);
        setFechaNacimiento(fechaNacimiento);
        setFechaFallecimiento(fechaFallecimiento);
        setHoraDeceso(horaDeceso);
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Ingrese una fecha de nacimiento válida (no futura).");
        }
        this.fechaNacimiento = fechaNacimiento;
    }

    public LocalDate getFechaFallecimiento() {
        return fechaFallecimiento;
    }

    public void setFechaFallecimiento(LocalDate fechaFallecimiento) {
        if (fechaFallecimiento == null || fechaFallecimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Ingrese una fecha de fallecimiento válida (no futura).");
        }
        if (fechaNacimiento != null && fechaFallecimiento.isBefore(fechaNacimiento)) {
            throw new IllegalArgumentException("La fecha de fallecimiento no puede ser anterior al nacimiento.");
        }
        this.fechaFallecimiento = fechaFallecimiento;
    }

    public LocalTime getHoraDeceso() {
        return horaDeceso;
    }

    public void setHoraDeceso(LocalTime horaDeceso) {
        if (horaDeceso == null) {
            throw new IllegalArgumentException("Ingrese la hora del deceso.");
        }
        this.horaDeceso = horaDeceso;
    }
}
