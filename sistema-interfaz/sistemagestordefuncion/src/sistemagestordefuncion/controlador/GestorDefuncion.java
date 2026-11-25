package sistemagestordefuncion.controlador;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import sistemagestordefuncion.modelo.CertificadoMedico;
import sistemagestordefuncion.modelo.CertificadoRepositorio;
import sistemagestordefuncion.modelo.Fallecido;
import sistemagestordefuncion.modelo.Medico;
import sistemagestordefuncion.modelo.Usuario;
import sistemagestordefuncion.modelo.UsuarioRepositorio;

public class GestorDefuncion {

    private final UsuarioRepositorio usuarioRepo;
    private final CertificadoRepositorio certificados;

    public GestorDefuncion() {
        usuarioRepo = new UsuarioRepositorio();
        certificados = new CertificadoRepositorio();
    }

    // ---------- Usuarios ----------

    public void registrar(String correo, String clave, String dni, String nombres,
            String apellidos, String colegiatura, String especialidad) {
        Medico medico = new Medico(dni, nombres, apellidos, colegiatura, especialidad);
        Usuario nuevo = new Usuario(correo, clave, medico);

        if (usuarioRepo.existeCorreo(nuevo.getCorreoElectronico())) {
            throw new IllegalArgumentException("El correo ya está registrado.");
        }
        if (usuarioRepo.existeDniMedico(medico.getDni())) {
            throw new IllegalArgumentException("El DNI ya está registrado.");
        }
        if (usuarioRepo.existeColegiatura(medico.getColegiatura())) {
            throw new IllegalArgumentException("La colegiatura ya está registrada.");
        }

        if (!usuarioRepo.registrar(nuevo)) {
            throw new IllegalArgumentException("Error al guardar el usuario en la base de datos.");
        }
    }

    public Usuario autenticar(String correo, String clave) {
        if (correo == null || clave == null) {
            return null;
        }
        return usuarioRepo.iniciarSesion(correo.trim(), clave);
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
        
        if (!certificados.agregar(certificado)) {
            throw new IllegalArgumentException("Error al guardar el certificado en la base de datos.");
        }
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
