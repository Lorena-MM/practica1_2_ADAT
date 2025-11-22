package org.practica;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import java.util.List;

/**
 * JuegosList
 *
 * @params: Ninguno
 * @return: Ninguno
 * <p>
 * Esta clase se usa para agrupar varios objetos {@link Juego} y facilitar su conversión a formato XML o
 * desde XML usando la librería Jackson.
 */
public class JuegosList {

    @JacksonXmlElementWrapper(useWrapping = false)
    @JacksonXmlProperty(localName = "juego")
    private List<Juego> juegos;

    /**
     * JuegosList
     * @params :Ninguno
     * @return :Ninguno
     *
     * Constructor vacío necesario para que Jackson pueda convertir los datos XML.
     */
    public JuegosList() {}

    /**
     * JuegosList
     *
     * @params: juegos, Lista de objetos, {@link Juego} que representa la colección.
     * @return: Ninguno
     * <p>
     * Constructor que inicializa la lista de juegos.
     */
    public JuegosList(List<Juego> juegos) {
        this.juegos = juegos;
    }

    /**
     * getJuegos
     *
     * @params: Ninguno
     * @return: lista de objetos, {@link Juego}.
     * <p>
     * Devuelve la lista de juegos.
     */
    public List<Juego> getJuegos() {
        return juegos; }

    /**
     * setJuegos
     *
     * @params: juegos, lista de objetos, {@link Juego} a asignar.
     * @return: Ninguno
     * <p>
     * Establece una nueva lista de juegos.
     */
    public void setJuegos(List<Juego> juegos) {
        this.juegos = juegos; }
}
