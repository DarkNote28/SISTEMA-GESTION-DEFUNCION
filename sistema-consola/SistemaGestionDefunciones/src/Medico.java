
import java.time.*;

public class Medico extends Persona{
    private String colegiatura;
    private String especialidad;

    public Medico(String codigo, String nombres, String apellidos,LocalDate fechaNacimiento, String telefono,String colegiatura, 
            String especialidad) 
    {
        super(codigo, nombres, apellidos, fechaNacimiento, telefono);
        setColegiatura(colegiatura);
        setEspecialidad(especialidad);
    }

    public String getColegiatura() 
    { 
        return colegiatura; 
    }

    public void setColegiatura(String colegiatura) 
    {
        if (colegiatura == null || colegiatura.trim().isEmpty())
        {
            throw new IllegalArgumentException("La colegiatura no puede ser nulo ni vacia.");
        }
        this.colegiatura = colegiatura.trim();
    }

    public String getEspecialidad() 
    { 
        return especialidad; 
    }

    public void setEspecialidad(String especialidad) 
    {
        if (especialidad == null || especialidad.trim().isEmpty())
        {
            throw new IllegalArgumentException("La especialidad no puede ser nula ni vacia.");
        }
        this.especialidad = especialidad.trim();
    }

    @Override
    public String getTipo() 
    { 
        return "MEDICO"; 
    }

    @Override
    public void mostrarInformacion() 
    {
        System.out.println("===== MEDICO =====");
        super.mostrarInformacion();
        System.out.println("Colegiatura: " + colegiatura);
        System.out.println("Especialidad: " + especialidad);
    }
}
