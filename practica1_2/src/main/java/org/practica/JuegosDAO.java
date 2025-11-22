package org.practica;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import java.io.InputStream;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import java.util.ArrayList;
import java.io.File;

/**
 * *JuegosDAO
 *
 * @params: Ninguno
 * @return: Ninguno
 * <p>
 * Incluye métodos para crear la tabla, insertar registros manualmente, importar datos desde un
 * archivo XML y exportar el contenido de la base de datos a un archivo XML.
 * Usa la clase {@link Conexion} para acceder a la base de datos PostgreSQL y las clases {@link Juego}
 * y {@link JuegosList} para el manejo de datos.
 */
public class JuegosDAO {

    /**
     * createTable
     *
     * @params: Ninguno
     * @return: Ninguno
     * <p>
     * Crea la tabla 'juegos' en la base de datos si no existe previamente.
     * La tabla contiene información como título, plataforma, género, año, desarrollador, editor,
     * edición especial, estado, valor estimado y notas.
     */
    public static void createTable() {
        try {
            String sql = "CREATE TABLE IF NOT EXISTS juegos (" +
                    "id SERIAL PRIMARY KEY, " +
                    "titulo VARCHAR(100)," +
                    "plataforma VARCHAR(100)," +
                    "genero VARCHAR(50)," +
                    "año INT," +
                    "desarrollador VARCHAR(100)," +
                    "editor VARCHAR(100)," +
                    "esEdicionEspecial BOOLEAN," +
                    "estado VARCHAR(100)," +
                    "valorEstimado DECIMAL," +
                    "notas VARCHAR(200)" +
                    ")";
            Statement statement = Conexion.getConnection().createStatement();
            statement.executeUpdate(sql);

            statement.close();
            System.out.println("La tabla 'juegos' ha sido creada o ya existia");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * insertarJuegos
     *
     * @params: Ninguno
     * @return: Ninguno
     * @throws SQLException si ocurre un error al ejecutar las inserciones.
     * <p>
     * Inserta un conjunto de juegos  en la base de datos. Cada uno tiene información como título,
     * plataforma, género, año, desarrollador, editor, si es edición especial, estado, valor estimado y notas.
     */
    public static void insertarJuegos() throws SQLException {

        String querySql = "INSERT INTO juegos (titulo, plataforma, genero, año, desarrollador, editor, esEdicionEspecial, estado, valorEstimado, notas) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement statement = Conexion.getConnection().prepareStatement(querySql);

        Object[][] juegos = {
                {"Super Mario Bros.", "NES", "Plataformas", 1985, "Nintendo EAD", "Nintendo", false, "Nuevo", 60.00, "Edición clásica sin abrir."},
                {"Final Fantasy VII", "PlayStation", "Rol", 1997, "Square", "Sony", true, "Usado", 85.50, "Contiene tres discos originales y manual."},
                {"Halo: Combat Evolved", "Xbox", "Acción", 2001, "Bungie", "Microsoft Game Studios", false, "Usado", 40.00, "Incluye caja original con leve desgaste."},
                {"The Witcher 3: Wild Hunt", "PC", "Rol", 2015, "CD Projekt Red", "Bandai Namco", true, "Nuevo", 49.99, "Edición GOTY con todas las expansiones."},
                {"God of War", "PlayStation 4", "Acción/Aventura", 2018, "Santa Monica Studio", "Sony Interactive Entertainment", false, "Nuevo", 35.00, "Incluye código digital y arte de portada reversible."}
        };

        //      FORMA MAS REDUCIDA DE HACERLO PROPUESTA POR LA IA, AUN TENGO QUE PROBAR SU FUNCIONAMIENTO
        //        for (Object[] j : juegos) {
        //            for (int i = 0; i < j.length; i++) statement.setObject(i + 1, j[i]);
        //            statement.executeUpdate();
        //        }

        for (Object[] j : juegos) {
            statement.setString(1, (String) j[0]);
            statement.setString(2, (String) j[1]);
            statement.setString(3, (String) j[2]);
            statement.setInt(4, (Integer) j[3]);
            statement.setString(5, (String) j[4]);
            statement.setString(6, (String) j[5]);
            statement.setBoolean(7, (Boolean) j[6]);
            statement.setString(8, (String) j[7]);
            statement.setDouble(9, (Double) j[8]);
            statement.setString(10, (String) j[9]);
            statement.executeUpdate();
        }

        statement.close();
        System.out.println("Juegos insertados correctamente.");
    }

    /**
     * importarDesdeXML
     *
     * @params: filePath (ruta del archivo XML dentro de los recursos del proyecto).
     * @return: Ninguno
     * <p>
     * Importa una lista de juegos desde un archivo XML e inserta cada uno en la base de datos.
     * Los datos se leen utilizando la librería Jackson.
     * Se usa {@link XmlMapper} para convertir el XML en un objeto {@link JuegosList}.
     * Cada juego de la lista se almacena en la tabla 'juegos' de la base de datos..
     */
    public static void importarDesdeXML(String filePath) {
        try {
            XmlMapper xmlMapper = new XmlMapper();

            InputStream is = JuegosList.class.getClassLoader().getResourceAsStream(filePath);
            if (is == null) {
                throw new RuntimeException("Archivo XML no encontrado: " + filePath);
            }

            JuegosList wrapper = xmlMapper.readValue(is, JuegosList.class);
            List<Juego> juegos = wrapper.getJuegos();

            String sql = "INSERT INTO juegos (titulo, plataforma, genero, año, desarrollador, editor, esEdicionEspecial, estado, valorEstimado, notas) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = Conexion.getConnection().prepareStatement(sql);


            int contador = 0;
            for (Juego j : juegos) {
                ps.setString(1, j.getTitulo());
                ps.setString(2, j.getPlataforma());
                ps.setString(3, j.getGenero());
                ps.setInt(4, j.getYear());
                ps.setString(5, j.getDesarrollador());
                ps.setString(6, j.getEditor());
                ps.setBoolean(7, j.isEsEdicionEspecial());
                ps.setString(8, j.getEstado());
                ps.setDouble(9, j.getValorEstimado());
                ps.setString(10, j.getNotas());
                ps.executeUpdate();
                contador++;
            }

            ps.close();
            System.out.println("Se importaron " + contador + " juegos desde el XML y se insertaron en la Base de Datos.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * exportarAXML
     *
     * @params: filePath (ruta donde se generará el archivo XML resultante).
     * @return: Ninguno
     * <p>
     * Exporta todos los juegos de la base de datos a un archivo XML de forma legible.
     * El método obtiene los registros de la tabla 'juegos', los convierte en objetos {@link Juego},
     * los agrupa en un {@link JuegosList} y genera un archivo XML que puede ser leído fácilmente.
     */
    public static void exportarAXML(String filePath) {
        try {
            String sql = "SELECT * FROM juegos";
            PreparedStatement ps = Conexion.getConnection().prepareStatement(sql);
            var resultQuery = ps.executeQuery();

            List<Juego> juegos = new ArrayList<>();

            while (resultQuery.next()) {
                Juego j = new Juego(
                        resultQuery.getString("titulo"),
                        resultQuery.getString("plataforma"),
                        resultQuery.getString("genero"),
                        resultQuery.getInt("año"),
                        resultQuery.getString("desarrollador"),
                        resultQuery.getString("editor"),
                        resultQuery.getBoolean("esEdicionEspecial"),
                        resultQuery.getString("estado"),
                        resultQuery.getDouble("valorEstimado"),
                        resultQuery.getString("notas")
                );
                juegos.add(j);
            }

            ps.close();


            JuegosList wrapper = new JuegosList(juegos);


            XmlMapper xmlMapper = new XmlMapper();
            xmlMapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), wrapper);

            System.out.println("Se ha exportado correctamente el contenido a: " + filePath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}



