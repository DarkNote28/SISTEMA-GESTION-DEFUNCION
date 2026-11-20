package sistemagestordefuncion.modelo;

public class Persona {

    private static final String PATRON_NOMBRE = "\\p{L}+([ '\\-]\\p{L}+)*";

    private String dni;
    private String nombres;
    private String apellidos;

    public Persona(String dni, String nombres, String apellidos) {
        setDni(dni);
        setNombres(nombres);
        setApellidos(apellidos);
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        if (dni == null || !dni.trim().matches("\\d{8}")) {
            throw new IllegalArgumentException("El DNI debe tener 8 dígitos.");
        }
        this.dni = dni.trim();
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        if (nombres == null || !nombres.trim().matches(PATRON_NOMBRE)) {
            throw new IllegalArgumentException("Ingrese nombres válidos (solo letras).");
        }
        this.nombres = nombres.trim();
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        if (apellidos == null || !apellidos.trim().matches(PATRON_NOMBRE)) {
            throw new IllegalArgumentException("Ingrese apellidos válidos (solo letras).");
        }
        this.apellidos = apellidos.trim();
    }

    @Override
    public String toString() {
        return String.format("DNI: %s | Nombre: %s | Apellidos: %s |", dni, nombres, apellidos);
    }
}

