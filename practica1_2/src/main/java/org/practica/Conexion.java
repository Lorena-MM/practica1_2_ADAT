package org.practica;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Conexion
 *
 * @params: Ninguno
 * @return: Ninguno
 * <p>
 * Clase que gestiona la conexión con la base de datos PostgreSQL.
 * Contiene métodos para establecer y obtener la conexión a la base de datos.
 */
public class Conexion {

    private static final String url = "jdbc:postgresql://localhost:5433/postgres";
    private static final String user = "postgres";
    private static final String pass = "1234";
    private static Connection connection;


    /**
     * Connect
     *
     * @params: Ninguno
     * @return: Ninguno
     * @throws SQLException Lanza una excepción si ocurre un error al intentar conectarse.
     * <p>
     * Establece la conexión con la base de datos PostgreSQL utilizando los parámetros definidos.
     */
    public static void Connect() throws SQLException {
        connection = DriverManager.getConnection(url, user, pass);
    }

    /**
     * getConnection
     *
     * @params: Ninguno
     * @return: Connection, es decir, la conexión actual con la base de datos, o null si todavía no se ha conectado.
     * <p>
     * Devuelve la conexión actual con la base de datos.
     */
    public static Connection getConnection() {

        return connection;
    }
}
