package sistemagestordefuncion.dao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionDB {

    public static Connection conectar() {
        Properties props = new Properties();
        try (InputStream is = ConexionDB.class.getResourceAsStream("/config.properties")) {
            if (is == null) {
                System.out.println("Error: No se encontró config.properties en src");
                return null;
            }
            props.load(is);
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                    props.getProperty("db.url"),
                    props.getProperty("db.user"),
                    props.getProperty("db.password")
            );
        } catch (IOException | ClassNotFoundException | SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }
}
