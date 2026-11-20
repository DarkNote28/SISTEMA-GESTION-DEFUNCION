package sistemagestordefuncion.controlador;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import sistemagestordefuncion.modelo.CertificadoMedico;
import sistemagestordefuncion.modelo.CertificadoRepositorio;
import sistemagestordefuncion.modelo.Fallecido;
import sistemagestordefuncion.modelo.Medico;
import sistemagestordefuncion.modelo.Usuario;

public class GestorDefuncion {

    private final ArrayList<Usuario> usuarios;
    private final CertificadoRepositorio certificados;

    public GestorDefuncion() {
        usuarios = new ArrayList<>();
        certificados = new CertificadoRepositorio();
    }

    // ---------- Usuarios ----------

    public void registrar(String correo, String clave, String dni, String nombres,
            String apellidos, String colegiatura, String especialidad) {
        Medico medico = new Medico(dni, nombres, apellidos, colegiatura, especialidad);
        Usuario nuevo = new Usuario(correo, clave, medico);

        for (Usuario u : usuarios) {
            if (u.getCorreoElectronico().equalsIgnoreCase(nuevo.getCorreoElectronico())) {
                throw new IllegalArgumentException("El correo ya está registrado.");
            }
            if (u.getMedico().getDni().equals(medico.getDni())) {
                throw new IllegalArgumentException("El DNI ya está registrado.");
            }
            if (u.getMedico().getColegiatura().equals(medico.getColegiatura())) {
                throw new IllegalArgumentException("La colegiatura ya está registrada.");
            }
        }
        usuarios.add(nuevo);
    }

    public Usuario autenticar(String correo, String clave) {
        for (Usuario u : usuarios) {
            if (u.getCorreoElectronico().equalsIgnoreCase(correo.trim()) && u.getPassword().equals(clave)) {
                return u;
            }
        }
        return null;
    }

    // ---------- Certificados ----------
    public Fallecido crearFallecido(String dni, String nombres, String apellidos,
            LocalDate nacimiento, LocalDate fallecimiento, LocalTime hora) {
        Fallecido fallecido = new Fallecido(dni, nombres, apellidos, nacimiento, fallecimiento, hora);
        if (fallecimiento.equals(LocalDate.now()) && hora.isAfter(LocalTime.now())) {
            throw new IllegalArgumentException("La hora del deceso no puede ser futura.");
        }
        if (certificados.existePorDni(fallecido.getDni())) {
            throw new IllegalArgumentException("Ya existe un certificado para ese DNI.");
        }
        return fallecido;
    }

    public CertificadoMedico emitirCertificado(Medico medico, Fallecido fallecido, String causa) {
        if (certificados.existePorDni(fallecido.getDni())) {
            throw new IllegalArgumentException("Ya existe un certificado para este DNI.");
        }
        CertificadoMedico certificado = new CertificadoMedico(
                certificados.getSiguienteId(), LocalDate.now(), causa, medico, fallecido);
        certificados.agregar(certificado);
        return certificado;
    }

    public int getSiguienteIdCertificado() {
        return certificados.getSiguienteId();
    }

    public CertificadoMedico buscarCertificadoPorDni(String dni) {
        if (dni == null || !dni.trim().matches("\\d{8}")) {
            throw new IllegalArgumentException("El DNI debe tener 8 dígitos.");
        }
        return certificados.buscarPorDni(dni.trim());
    }

    public ArrayList<CertificadoMedico> listarCertificados(Medico medico) {
        return certificados.listarPorMedico(medico);
    }
}

