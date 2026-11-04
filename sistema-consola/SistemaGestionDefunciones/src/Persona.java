public abstract class Persona {
    private String dni;
    private String nombres;
    private String apellidos;

    public Persona(String dni, String nombres, String apellidos) 
    {
        setDni(dni);
        setNombres(nombres);
        setApellidos(apellidos);
    }

    public String getDni() { 
        return dni; 
    }
   
    public void setDni(String dni) {
        if (dni == null || !dni.trim().matches("\\d{8}"))
        {
            throw new IllegalArgumentException("El DNI debe tener 8 digitos.");
        }
        this.dni = dni.trim();
    }
    
    public String getNombres() { 
        return nombres; 
    }

    public void setNombres(String nombres) 
    {
        if (nombres == null || nombres.trim().isEmpty())
        {
            throw new IllegalArgumentException("Los nombres no pueden ser nulos ni vacios.");
        }
        this.nombres = nombres.trim();
    }

    public String getApellidos() {
        return apellidos; 
    }
    
    public void setApellidos(String apellidos) 
    {
        if (apellidos == null || apellidos.trim().isEmpty())
        {
            throw new IllegalArgumentException("Los apellidos no pueden ser nulos ni vacios.");
        }
        this.apellidos = apellidos.trim();
    }

    public void mostrarInformacion() 
    {
        System.out.println("DNI: " + dni);
        System.out.println("Nombres: " + nombres);
        System.out.println("Apellidos: " + apellidos);
    }
}