package sistemagestordefuncion.modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
public class ConexionDB {

    private static final String URL
            = "jdbc:mysql://localhost:3306/SistemaDefuncion";
     private static final String URL_SERVIDOR =
            "jdbc:mysql://localhost:3306/?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "3885181";

    public static Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }

    public static boolean inicializarBaseDatos() {
        String crearBD =
                "CREATE DATABASE IF NOT EXISTS universidad";

        String crearTabla =
                "CREATE TABLE IF NOT EXISTS universidad.estudiantes ("
                + "codigo  VARCHAR(20)  PRIMARY KEY, "
                + "nombre  VARCHAR(100) NOT NULL, "
                + "carrera VARCHAR(60)  NOT NULL)";

        try (Connection cn =
                     DriverManager.getConnection(URL_SERVIDOR, USER, PASSWORD);
             Statement st = cn.createStatement()) {

            st.executeUpdate(crearBD);
            st.executeUpdate(crearTabla);
            return true;

        } catch (SQLException e) {
            System.out.println("Error al crear BD/tabla: " + e.getMessage());
            return false;
        }
    }
}