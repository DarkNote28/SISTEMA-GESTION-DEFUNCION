import java.time.*;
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
        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now()))
        {
            throw new IllegalArgumentException("La fecha de nacimiento no es valida.");
        }
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public LocalDate getFechaFallecimiento() {
        return fechaFallecimiento;
    }

    public void setFechaFallecimiento(LocalDate fechaFallecimiento) {
        this.fechaFallecimiento = fechaFallecimiento;
    }

    public LocalTime getHoraDeceso() {
        return horaDeceso;
    }

    public void setHoraDeceso(LocalTime horaDeceso) {
        this.horaDeceso = horaDeceso;
    }
}
