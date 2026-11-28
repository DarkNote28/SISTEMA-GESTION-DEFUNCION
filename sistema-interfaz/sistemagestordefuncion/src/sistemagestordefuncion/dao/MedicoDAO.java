package sistemagestordefuncion.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import sistemagestordefuncion.modelo.*;

public class MedicoDAO {

    private final PersonaDAO personaRepo = new PersonaDAO();

    // Método para usar dentro de una transacción (ej. al crear Usuario)
    public boolean registrar(Medico medico, Connection con) throws SQLException {
        if (!personaRepo.existe(medico.getDni(), con)) {
            personaRepo.registrar(medico, con);
        }

        String sql = "INSERT INTO Medico (dni_medico, colegiatura, especialidad) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, medico.getDni());
            ps.setString(2, medico.getColegiatura());
            ps.setString(3, medico.getEspecialidad());
            return ps.executeUpdate() > 0;
        }
    }

    // Método independiente
    public boolean registrar(Medico medico) {
        try (Connection con = ConexionDB.conectar()) {
            con.setAutoCommit(false);
            registrar(medico, con);
            con.commit();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al registrar medico: " + e.getMessage());
            return false;
        }
    }
}
