
package sistemagestordefuncion.modelo;


public class Usuario {
    private String correoElectronico;
    private String password;
    private Medico medico;

    public Usuario(String correoElect, String password, Medico medico) {
        setCorreoElectronico(correoElect);
        setPassword(password);
        this.medico = medico;
    }

  
    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        if(correoElectronico == null || correoElectronico.trim().isEmpty())
        {
            throw new IllegalArgumentException("El correo electronico no puede ser nulo ni vacia.");
        }
        this.correoElectronico = correoElectronico;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if(password == null || password.trim().isEmpty())
        {
            throw new IllegalArgumentException("La contraseña no puede ser nulo ni vacia.");
        }
        this.password = password;
    }

    public Medico getMedico() {
        return medico;
    }
}
