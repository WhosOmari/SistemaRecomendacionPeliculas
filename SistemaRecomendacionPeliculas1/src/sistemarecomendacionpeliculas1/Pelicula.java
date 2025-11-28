package sistemarecomendacionpeliculas1;

import java.io.Serializable;

/**
 * Clase que representa una Película en el sistema
 * Equipo: [Fredd Castellón, Sebastián López, Eminson Álvarez, Harold Burgos]
 */
public class Pelicula implements Serializable {
    private String titulo;
    private String genero;
    private String director;
    private int anio;
    private double calificacion;
    
    public Pelicula() {}
    
    public Pelicula(String titulo, String genero, String director, int anio, double calificacion) {
        this.titulo = titulo;
        this.genero = genero;
        this.director = director;
        this.anio = anio;
        this.calificacion = calificacion;
    }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    
    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
    
    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }
    
    public double getCalificacion() { return calificacion; }
    public void setCalificacion(double calificacion) { this.calificacion = calificacion; }
    
    @Override
    public String toString() {
        return titulo + " (" + anio + ") - " + genero + " - " + calificacion + "⭐";
    }
}