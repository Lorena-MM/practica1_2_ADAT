package org.practica;

import java.sql.SQLException;

/**
 * Main
 *
 * @params: Ninguno
 * @return: Ninguno
 * @throws SQLException si ocurre algún error de base de datos.
 * <p>
 * Clase principal que ejecuta la aplicación de gestión de videojuegos.
 * Realiza la conexión a la base de datos, crea la tabla de juegos si no existe, inserta juegos
 * predefinidos, importa juegos desde un archivo XML y exporta los datos de la base de datos a
 * un archivo XML.
 */
public class Main {
    public static void main(String[] args) throws SQLException {

        Conexion.Connect();
        JuegosDAO.createTable();
        JuegosDAO.insertarJuegos();
        JuegosDAO.importarDesdeXML("Games.XML");

        String exportPath = "salida.xml";
        JuegosDAO.exportarAXML(exportPath);

    }

}
