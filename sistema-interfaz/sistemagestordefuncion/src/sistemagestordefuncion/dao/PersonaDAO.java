package sistemagestordefuncion.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import sistemagestordefuncion.modelo.*;

public class PersonaDAO {

    public boolean registrar(Persona persona, Connection con) throws SQLException {
        String sql = "INSERT INTO Persona (dni, nombres, apellidos) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, persona.getDni());
            ps.setString(2, persona.getNombres());
            ps.setString(3, persona.getApellidos());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean existe(String dni, Connection con) throws SQLException {
        String sql = "SELECT 1 FROM Persona WHERE dni = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
