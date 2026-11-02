import java.time.*;
public abstract class Persona {
    private String codigo;
    private String nombres;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private String telefono;

    public Persona(String codigo, String nombres, String apellidos,LocalDate fechaNacimiento, String telefono) 
    {
        setCodigo(codigo);
        setNombres(nombres);
        setApellidos(apellidos);
        setFechaNacimiento(fechaNacimiento);
        setTelefono(telefono);
    }

    public String getCodigo() { return codigo; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public String getTelefono() { return telefono; }
    

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty())
        {
            throw new IllegalArgumentException("El codigo no puede ser nulo ni vacio.");
        }
        this.codigo = codigo.trim();
    }

    public void setNombres(String nombres) 
    {
        if (nombres == null || nombres.trim().isEmpty())
        {
            throw new IllegalArgumentException("Los nombres no pueden ser nulos ni vacios.");
        }
        this.nombres = nombres.trim();
    }

    public void setApellidos(String apellidos) 
    {
        if (apellidos == null || apellidos.trim().isEmpty())
        {
            throw new IllegalArgumentException("Los apellidos no pueden ser nulos ni vacios.");
        }
        this.apellidos = apellidos.trim();
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) 
    {
        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now()))
        {
            throw new IllegalArgumentException("La fecha de nacimiento no es valida.");
        }
        this.fechaNacimiento = fechaNacimiento;
    }

    public void setTelefono(String telefono) 
    {
        if (telefono == null || telefono.trim().isEmpty())
        {            
            throw new IllegalArgumentException("El telefono no puede ser nulo ni vacio.");
        }
        this.telefono = telefono.trim();
    }

    public abstract String getTipo();

    public void mostrarInformacion() 
    {
        System.out.println("Código: " + codigo);
        System.out.println("Nombres: " + nombres);
        System.out.println("Apellidos: "+ apellidos);
        System.out.println("Fecha de nacimiento: " + fechaNacimiento);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Tipo: " + getTipo());
    }
}
