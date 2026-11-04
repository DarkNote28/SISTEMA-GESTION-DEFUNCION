
public class Medico extends Persona{
    private String colegiatura;
    private String especialidad;

    public Medico(String dni, String nombres, String apellidos,String colegiatura, 
            String especialidad) 
    {
        super(dni, nombres, apellidos);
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
}
