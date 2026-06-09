package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    Connection con;

    public Connection getConnection() {
        try {
            String host = System.getenv().getOrDefault("DB_HOST", "localhost");
            String port = System.getenv().getOrDefault("DB_PORT", "3306");
            String database = System.getenv().getOrDefault("DB_NAME", "sis_java");
            String timezone = System.getenv().getOrDefault("DB_TIMEZONE", "UTC");
            String user = System.getenv().getOrDefault("DB_USER", "root");
            String password = System.getenv().getOrDefault("DB_PASSWORD", "");
            String myBD = "jdbc:mysql://" + host + ":" + port + "/" + database + "?serverTimezone=" + timezone;
            con = DriverManager.getConnection(myBD, user, password);
            return con;
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return null;
    }

}
