package sistemagestordefuncion.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Time;
import sistemagestordefuncion.modelo.*;

public class FallecidoDAO {

    private final PersonaDAO personaRepo = new PersonaDAO();

    public boolean registrar(Fallecido f, Connection con) throws SQLException {
        if (!personaRepo.existe(f.getDni(), con)) {
            personaRepo.registrar(f, con);
        }

        String sql = "INSERT INTO Fallecido (dni_fallecido, fecha_nacimiento, fecha_fallecimiento, "
                   + "hora_deceso, sexo, nacionalidad, departamento, provincia, distrito, "
                   + "sitio_ocurrencia, direccion) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, f.getDni());
            ps.setDate(2, Date.valueOf(f.getFechaNacimiento()));
            ps.setDate(3, Date.valueOf(f.getFechaFallecimiento()));
            ps.setTime(4, Time.valueOf(f.getHoraDeceso()));
            ps.setString(5, f.getSexo());
            ps.setString(6, f.getNacionalidad());
            ps.setString(7, f.getDepartamento());
            ps.setString(8, f.getProvincia());
            ps.setString(9, f.getDistrito());
            ps.setString(10, f.getSitioOcurrencia());
            ps.setString(11, f.getDireccion());
            return ps.executeUpdate() > 0;
        }
    }
}
