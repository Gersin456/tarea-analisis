package beta;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    Connection conectar = null;

    String cadena = "jdbc:sqlserver://localhost:1433;"
            + "databaseName=SistemaAgua;"
            + "integratedSecurity=true;"
            + "encrypt=true;"
            + "trustServerCertificate=true";

    public Connection establecerConexion() {

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            conectar = DriverManager.getConnection(cadena);

            System.out.println("Conexion Exitosa");

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println("Error de conexion: " + e.toString());

        }

        return conectar;
    }
}