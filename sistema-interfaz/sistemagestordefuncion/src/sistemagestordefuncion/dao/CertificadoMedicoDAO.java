package sistemagestordefuncion.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import sistemagestordefuncion.modelo.*;

public class CertificadoMedicoDAO {

    private final FallecidoDAO fallecidoRepo = new FallecidoDAO();

    public boolean agregar(CertificadoMedico cert) {
        String sql = "INSERT INTO CertificadoMedico (fecha_emision, causa_muerte, dni_medico, dni_fallecido) "
                   + "VALUES (?, ?, ?, ?)";
        Connection con = null;

        try {
            con = ConexionDB.conectar();
            con.setAutoCommit(false);

            Fallecido fallecido = cert.getFallecido();
            fallecidoRepo.registrar(fallecido, con);

            try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setDate(1, Date.valueOf(cert.getFechaEmision()));
                ps.setString(2, cert.getCausaMuerte());
                ps.setString(3, cert.getMedico().getDni());
                ps.setString(4, fallecido.getDni());
                ps.executeUpdate();
            }

            con.commit();
            return true;

        } catch (SQLException e) {
            if (con != null) {
                try { con.rollback(); } catch (SQLException ex) {}
            }
            System.out.println("Error al registrar certificado: " + e.getMessage());
            return false;
        } finally {
            if (con != null) {
                try { con.setAutoCommit(true); con.close(); } catch (SQLException e) {}
            }
        }
    }

    public boolean existePorDni(String dniFallecido) {
        String sql = "SELECT 1 FROM CertificadoMedico WHERE dni_fallecido = ?";
        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dniFallecido);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar certificado: " + e.getMessage());
            return false;
        }
    }

    public int getSiguienteId() {
        String sql = "SELECT IFNULL(MAX(id_certificado), 0) + 1 AS siguiente FROM CertificadoMedico";
        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("siguiente");
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener siguiente ID: " + e.getMessage());
        }
        return 1;
    }

    public CertificadoMedico buscarPorDni(String dniFallecido) {
        String sql = "SELECT c.id_certificado, c.fecha_emision, c.causa_muerte, "
                   + "pm.dni AS dni_med, pm.nombres AS nom_med, pm.apellidos AS ape_med, "
                   + "m.colegiatura, m.especialidad, "
                   + "pf.dni AS dni_fal, pf.nombres AS nom_fal, pf.apellidos AS ape_fal, "
                   + "f.fecha_nacimiento, f.fecha_fallecimiento, f.hora_deceso, f.sexo, "
                   + "f.nacionalidad, f.departamento, f.provincia, f.distrito, "
                   + "f.sitio_ocurrencia, f.direccion "
                   + "FROM CertificadoMedico c "
                   + "INNER JOIN Medico m ON c.dni_medico = m.dni_medico "
                   + "INNER JOIN Persona pm ON m.dni_medico = pm.dni "
                   + "INNER JOIN Fallecido f ON c.dni_fallecido = f.dni_fallecido "
                   + "INNER JOIN Persona pf ON f.dni_fallecido = pf.dni "
                   + "WHERE c.dni_fallecido = ?";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dniFallecido);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Medico medico = new Medico(
                        rs.getString("dni_med"),
                        rs.getString("nom_med"),
                        rs.getString("ape_med"),
                        rs.getString("colegiatura"),
                        rs.getString("especialidad")
                    );
                    Fallecido f = construirFallecido(rs);
                    return new CertificadoMedico(
                        rs.getInt("id_certificado"),
                        rs.getDate("fecha_emision").toLocalDate(),
                        rs.getString("causa_muerte"),
                        medico,
                        f
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar certificado por DNI: " + e.getMessage());
        }
        return null;
    }

    public ArrayList<CertificadoMedico> listarPorMedico(Medico medico) {
        ArrayList<CertificadoMedico> lista = new ArrayList<>();
        String sql = "SELECT c.id_certificado, c.fecha_emision, c.causa_muerte, "
                   + "pf.dni AS dni_fal, pf.nombres AS nom_fal, pf.apellidos AS ape_fal, "
                   + "f.fecha_nacimiento, f.fecha_fallecimiento, f.hora_deceso, f.sexo, "
                   + "f.nacionalidad, f.departamento, f.provincia, f.distrito, "
                   + "f.sitio_ocurrencia, f.direccion "
                   + "FROM CertificadoMedico c "
                   + "INNER JOIN Fallecido f ON c.dni_fallecido = f.dni_fallecido "
                   + "INNER JOIN Persona pf ON f.dni_fallecido = pf.dni "
                   + "WHERE c.dni_medico = ?";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, medico.getDni());

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Fallecido f = construirFallecido(rs);
                    CertificadoMedico cert = new CertificadoMedico(
                        rs.getInt("id_certificado"),
                        rs.getDate("fecha_emision").toLocalDate(),
                        rs.getString("causa_muerte"),
                        medico,
                        f
                    );
                    lista.add(cert);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al listar certificados: " + e.getMessage());
        }
        return lista;
    }

    private Fallecido construirFallecido(ResultSet rs) throws SQLException {
        Fallecido f = new Fallecido(
            rs.getString("dni_fal"),
            rs.getString("nom_fal"),
            rs.getString("ape_fal"),
            rs.getDate("fecha_nacimiento").toLocalDate(),
            rs.getDate("fecha_fallecimiento").toLocalDate(),
            rs.getTime("hora_deceso").toLocalTime()
        );
        f.setSexo(rs.getString("sexo"));
        f.setNacionalidad(rs.getString("nacionalidad"));
        f.setDepartamento(rs.getString("departamento"));
        f.setProvincia(rs.getString("provincia"));
        f.setDistrito(rs.getString("distrito"));
        f.setSitioOcurrencia(rs.getString("sitio_ocurrencia"));
        f.setDireccion(rs.getString("direccion"));
        return f;
    }
}
