package sistemagestordefuncion.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import sistemagestordefuncion.modelo.*;

public class UsuarioDAO {

    private final MedicoDAO medicoRepo = new MedicoDAO();

    public boolean registrar(Usuario usuario) {
        String sql = "INSERT INTO Usuario (correo_electronico, password, dni_medico) VALUES (?, ?, ?)";
        Connection con = null;

        try {
            con = ConexionDB.conectar();
            con.setAutoCommit(false);

            Medico medico = usuario.getMedico();
            medicoRepo.registrar(medico, con);

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, usuario.getCorreoElectronico());
                ps.setString(2, usuario.getPassword());
                ps.setString(3, medico.getDni());
                ps.executeUpdate();
            }

            con.commit();
            return true;

        } catch (SQLException e) {
            if (con != null) {
                try { con.rollback(); } catch (SQLException ex) {}
            }
            System.out.println("Error al registrar usuario: " + e.getMessage());
            return false;
        } finally {
            if (con != null) {
                try { con.setAutoCommit(true); con.close(); } catch (SQLException e) {}
            }
        }
    }

    public Usuario iniciarSesion(String correo, String password) {
        String sql = "SELECT u.correo_electronico, u.password, "
                   + "m.dni_medico, m.colegiatura, m.especialidad, "
                   + "p.nombres, p.apellidos "
                   + "FROM Usuario u "
                   + "INNER JOIN Medico m ON u.dni_medico = m.dni_medico "
                   + "INNER JOIN Persona p ON m.dni_medico = p.dni "
                   + "WHERE u.correo_electronico = ? AND u.password = ?";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (con == null) return null;
            ps.setString(1, correo);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Medico medico = new Medico(
                        rs.getString("dni_medico"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getString("colegiatura"),
                        rs.getString("especialidad")
                    );
                    return new Usuario(
                        rs.getString("correo_electronico"),
                        rs.getString("password"),
                        medico
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al iniciar sesión: " + e.getMessage());
        }
        return null;
    }

    public boolean existeCorreo(String correo) {
        return verificarExistencia("SELECT 1 FROM Usuario WHERE correo_electronico = ?", correo);
    }

    public boolean existeDniMedico(String dni) {
        return verificarExistencia("SELECT 1 FROM Medico WHERE dni_medico = ?", dni);
    }

    public boolean existeColegiatura(String colegiatura) {
        return verificarExistencia("SELECT 1 FROM Medico WHERE colegiatura = ?", colegiatura);
    }

    private boolean verificarExistencia(String sql, String parametro) {
        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, parametro);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Error en validación: " + e.getMessage());
            return false;
        }
    }
}
