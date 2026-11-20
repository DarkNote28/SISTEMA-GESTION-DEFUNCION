package sistemagestordefuncion.modelo;

public class Usuario {

    private static final String PATRON_CORREO = "^[^@ ]+@[^@ ]+\\.[^@ ]+$";

    private String correoElectronico;
    private String password;
    private Medico medico;

    public Usuario(String correoElect, String password, Medico medico) {
        setCorreoElectronico(correoElect);
        setPassword(password);
        setMedico(medico);
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        if (correoElectronico == null || !correoElectronico.trim().matches(PATRON_CORREO)) {
            throw new IllegalArgumentException("Ingrese un correo válido.");
        }
        this.correoElectronico = correoElectronico.trim();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingrese una contraseña.");
        }
        this.password = password;
    }

    public Medico getMedico() {
        return medico;
    }

    private void setMedico(Medico medico) {
        if (medico == null) {
            throw new IllegalArgumentException("El usuario debe tener un médico asociado.");
        }
        this.medico = medico;
    }
}

