package sistemagestordefuncion.controlador;

import java.util.*;
import sistemagestordefuncion.modelo.Usuario;
import sistemagestordefuncion.modelo.Medico;
import sistemagestordefuncion.modelo.CertificadoRepositorio;

public class GestorDefuncion {

    private final ArrayList<Usuario> usuarios;
    private final CertificadoRepositorio certificados;

    public GestorDefuncion() {
        usuarios = new ArrayList<>();
        certificados = new CertificadoRepositorio();
    }

    public CertificadoRepositorio getCertificados() {
        return certificados;
    }

    public void registrar(String correo, String clave, String dni, String nombres, String apellidos, String colegiatura, String especialidad) {
        correo = correo.trim();
        if (!correo.matches("^[^@ ]+@[^@ ]+\\.[^@ ]+$")) {
            throw new IllegalArgumentException("Ingrese un correo válido.");
        }
        if (clave.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingrese una contraseña.");
        }
        for (Usuario u : usuarios) {
            if (u.getCorreoElectronico().equalsIgnoreCase(correo)) {
                throw new IllegalArgumentException("El correo ya está registrado.");
            }
            if (u.getMedico().getDni().equals(dni.trim())) {
                throw new IllegalArgumentException("El DNI ya está registrado.");
            }
            if (u.getMedico().getColegiatura().equals(colegiatura.trim())) {
                throw new IllegalArgumentException("La colegiatura ya está registrada.");
            }
        }
        Medico medico = new Medico(dni, nombres, apellidos, colegiatura, especialidad);
        usuarios.add(new Usuario(correo, clave, medico));
    }

    public Usuario autenticar(String correo, String clave) {
        for (Usuario u : usuarios) {
            if (u.getCorreoElectronico().equalsIgnoreCase(correo.trim()) && u.getPassword().equals(clave)) {
                return u;
            }
        }
        return null;
    }
}
