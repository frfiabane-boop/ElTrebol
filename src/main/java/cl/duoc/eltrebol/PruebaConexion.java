package cl.duoc.eltrebol;
import cl.duoc.eltrebol.conexion.ConexionBD;
import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {
    public static void main(String[] args) {

        try (Connection conexion =
                     ConexionBD.obtenerConexion()) {

            System.out.println(
                    "Conexion exitosa a El Trebol");

        } catch (SQLException e) {

            System.out.println(
                    "Error de conexion: " + e.getMessage());
        }
    }
}
