package sistemarecomendacionpeliculas1;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa un Usuario del sistema
 * Equipo: [Fredd Castellón, Sebastián López, Eminson Álvarez, Harold Burgos]
 */
public class Usuario implements Serializable {
    private String nombre;
    private List<String> generosPreferidos;
    private List<String> peliculasVistas;
    
    public Usuario(String nombre) {
        this.nombre = nombre;
        this.generosPreferidos = new ArrayList<>();
        this.peliculasVistas = new ArrayList<>();
    }
    
    public String getNombre() { return nombre; }
    public List<String> getGenerosPreferidos() { return generosPreferidos; }
    public List<String> getPeliculasVistas() { return peliculasVistas; }
    
    public void agregarGeneroPreferido(String genero) {
        if (!generosPreferidos.contains(genero)) {
            generosPreferidos.add(genero);
        }
    }
    
    public void agregarPeliculaVista(String pelicula) {
        if (!peliculasVistas.contains(pelicula)) {
            peliculasVistas.add(pelicula);
        }
    }
}