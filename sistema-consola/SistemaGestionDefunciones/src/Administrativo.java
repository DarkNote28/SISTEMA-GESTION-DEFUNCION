import java.time.*;

public class Administrativo extends Persona{
    private String cargo;

    public Administrativo(String codigo, String nombres, String apellidos, LocalDate fechaNacimiento, String telefono, String cargo) {
        super(codigo, nombres, apellidos, fechaNacimiento, telefono);
        setCargo(cargo);
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
          if (cargo == null || cargo.trim().isEmpty())
        {
            throw new IllegalArgumentException("La especialidad no puede ser nula ni vacia.");
        }
        this.cargo = cargo;
    }

    @Override
    public String getTipo() 
    { 
        return "ADMINISTRATIVO"; 
    }

    @Override
    public void mostrarInformacion() 
    {
        System.out.println("===== ADMINISTRATIVO =====");
        super.mostrarInformacion();
        System.out.println("Cargo: " + cargo);
    }
}
