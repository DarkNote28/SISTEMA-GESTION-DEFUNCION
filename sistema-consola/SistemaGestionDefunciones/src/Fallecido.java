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
        if (fechaFallecimiento == null || fechaFallecimiento.isAfter(LocalDate.now()))
        {
            throw new IllegalArgumentException("La fecha de fallecimiento no es valida.");
        }
        if (fechaNacimiento != null && fechaFallecimiento.isBefore(fechaNacimiento))
        {
            throw new IllegalArgumentException("La fecha de fallecimiento no puede ser anterior al nacimiento.");
        }
        this.fechaFallecimiento = fechaFallecimiento;
    }

    public LocalTime getHoraDeceso() {
        return horaDeceso;
    }

    public void setHoraDeceso(LocalTime horaDeceso) {
        if (horaDeceso == null)
        {
            throw new IllegalArgumentException("La hora del deceso no puede ser nula.");
        }
        this.horaDeceso = horaDeceso;
    }

    @Override
    public void mostrarInformacion() 
    {
        super.mostrarInformacion();
        System.out.println("Fecha de nacimiento: " + fechaNacimiento);
        System.out.println("Fecha de fallecimiento: " + fechaFallecimiento);
        System.out.println("Hora del deceso: " + horaDeceso);
    }
}