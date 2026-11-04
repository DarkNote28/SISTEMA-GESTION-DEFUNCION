
public class Usuario {
    private String correoElect;
    private String password;
    private Medico medico;

    public Usuario(String correoElect, String password) {
        setCorreoElectronico(correoElect);
        setPassword(password);
    }

  
    public String getCorreoElectronico() {
        return correoElect;
    }

    public void setCorreoElectronico(String correoElect) {
        if(correoElect == null || correoElect.trim().isEmpty())
        {
            throw new IllegalArgumentException("El correo electronico no puede ser nulo ni vacia.");
        }
        this.correoElect = correoElect;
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
}
