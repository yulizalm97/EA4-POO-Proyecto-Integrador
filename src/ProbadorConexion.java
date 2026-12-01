import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


// ejecuta una consulta real (SELECT 1) para verificar que el motor responde.
public class ProbadorConexion {

    public ResultadoConexion probar(String url, String usuario, String clave) {
        try {
            if (url.contains("sqlite")) {
                Class.forName("org.sqlite.JDBC");
            } else if (url.contains("mysql")) {
                Class.forName("com.mysql.cj.jdbc.Driver");
            }

            // Try-with-resources cierra automáticamente Connection y Statement.
            try (Connection conexion = DriverManager.getConnection(url, usuario, clave);
                 Statement stmt = conexion.createStatement()) {

                if (conexion != null && !conexion.isClosed()) {
                    stmt.executeQuery("SELECT 1");
                    return new ResultadoConexion(true, "Conexión exitosa a la base de datos.");
                }
            }
            return new ResultadoConexion(false, "Estado de conexión desconocido.");

        } catch (ClassNotFoundException e) {
            return new ResultadoConexion(false, "Error: Driver no encontrado.\n" + e.getMessage());
        } catch (SQLException e) {
            return new ResultadoConexion(false, "Fallo de conexión a la BD.\n" + e.getMessage());
        }
    }
}