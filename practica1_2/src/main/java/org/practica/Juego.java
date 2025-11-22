package org.practica;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

/**
 * Juego
 *
 * @params: Ninguno
 * @return: Ninguno
 *<p>
 * Clase que representa un videojuego con sus principales características.
 * Se utiliza para convertir objetos a formato XML y viceversa. usando Jackson.
 */
public class Juego {

    @JacksonXmlProperty(localName = "titulo")
    private String titulo;
    @JacksonXmlProperty(localName = "plataforma")
    private String plataforma;
    @JacksonXmlProperty(localName = "genero")
    private String genero;
    @JacksonXmlProperty(localName = "año")
    private int year;
    @JacksonXmlProperty(localName = "desarrollador")
    private String desarrollador;
    @JacksonXmlProperty(localName = "editor")
    private String editor;
    @JacksonXmlProperty(localName = "esEdicionEspecial")
    private boolean esEdicionEspecial;
    @JacksonXmlProperty(localName = "estado")
    private String estado;
    @JacksonXmlProperty(localName = "valorEstimado")
    private double valorEstimado;
    @JacksonXmlProperty(localName = "notas")
    private String notas;

    /**
     * Juego
     *
     * @params: Ninguno
     * @return: Ninguno
     * <p>
     * Constructor vacío necesario para que Jackson pueda convertir los datos XML en un objeto de tipo Juego.
     */
    public Juego() {
    }

    /**
     * *Juego
     *
     * @params: titulo, plataforma, genero, year, desarrollador, editor, esEdicionEspecial, estado, valorEstimado, notas
     * @return: Ninguno
     * <p>
     * Constructor que inicializa todos los atributos del videojuego.
     */
    public Juego(String titulo, String plataforma, String genero, int year, String desarrollador, String editor, boolean esEdicionEspecial, String estado, double valorEstimado, String notas) {

        this.titulo = titulo;
        this.plataforma = plataforma;
        this.genero = genero;
        this.year = year;
        this.desarrollador = desarrollador;
        this.editor = editor;
        this.esEdicionEspecial = esEdicionEspecial;
        this.estado = estado;
        this.valorEstimado = valorEstimado;
        this.notas = notas;
    }

    /**
     * getTitulo
     *
     * @params: Ninguno
     * @return: String
     * <p>
     * Devuelve el título del videojuego.
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * getPlataforma
     *
     * @params: Ninguno
     * @return String
     * <p>
     * Devuelve la plataforma del videojuego (por ejemplo, PS5, PC, Xbox, etc.).
     */
    public String getPlataforma() {
        return plataforma;
    }

    /**
     * getGenero
     *
     * @params: Ninguno
     * @return String
     * <p>
     * Devuelve el género del videojuego (por ejemplo, acción, aventura, deportes, etc.).
     */
    public String getGenero() {
        return genero;
    }

    /**
     * getYear
     *
     * @params: Ninguno
     * @return int
     * <p>
     * Devuelve el año de lanzamiento del videojuego.
     */
    public int getYear() {
        return year;
    }

    /**
     * getDesarrollador
     *
     * @params: Ninguno
     * @return String
     * <p>
     * Devuelve el nombre del desarrollador del videojuego.
     */
    public String getDesarrollador() {
        return desarrollador;
    }

    /**
     * getEditor
     * <p>
     * @params: Ninguno
     * @return String
     *
     * Devuelve el nombre del editor o distribuidor del videojuego.
     */
    public String getEditor() {
        return editor;
    }

    /**
     * isEsEdicionEspecial
     * <p>
     * @params: Ninguno
     * @return boolean
     *
     * Indica si el videojuego es una edición especial.
     */
    public boolean isEsEdicionEspecial() {
        return esEdicionEspecial;
    }

    /**
     * getEstado
     *
     * @params: Ninguno
     * @return String
     * <p>
     * Devuelve el estado físico o de conservación del videojuego.
     */
    public String getEstado() {
        return estado;
    }

    /**
     * getValorEstimado
     *
     * @params: Ninguno
     * @return double
     * <p>
     * Devuelve el valor estimado del videojuego en el mercado.
     */
    public double getValorEstimado() {
        return valorEstimado;
    }

    /**
     * getNotas
     *
     * @params: Ninguno
     * @return String
     * <p>
     * Devuelve las notas o comentarios adicionales sobre el videojuego.
     */
    public String getNotas() {
        return notas;
    }


}
