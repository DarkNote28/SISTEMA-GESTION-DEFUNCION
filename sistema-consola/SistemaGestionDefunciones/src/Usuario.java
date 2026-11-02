/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USUARIO
 */
public class Usuario {
    private String id;
    private String correoElect;
    private String userName;
    private String password;

    public Usuario(String id, String correoElect, String userName, String password) {
        setId(id);
        setCorreoElectronico(correoElect);
        setUserName(userName);
        setPassword(password);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if(id == null || id.trim().isEmpty())
        {
            throw new IllegalArgumentException("El id no puede ser nulo ni vacia.");
        }
        this.id = id;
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
    
    public String getUserName() {
        return userName;
    }
    
    public void setUserName(String userName) {
        if(userName == null || userName.trim().isEmpty())
        {
            throw new IllegalArgumentException("El nombre de usuario no puede ser nulo ni vacia.");
        }
        this.userName = userName;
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
