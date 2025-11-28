package sistemarecomendacionpeliculas1;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que implementa el sistema de recomendaciones
 * Equipo: [Fredd Castellón, Sebastián López, Eminson Álvarez, Harold Burgos]
 */
public class Recomendador implements SistemaRecomendacion {
    private List<Pelicula> peliculas;
    
    public Recomendador(List<Pelicula> peliculas) {
        this.peliculas = peliculas;
    }
    
    @Override
    public List<Pelicula> generarRecomendaciones(Usuario usuario) {
        List<Pelicula> recomendaciones = new ArrayList<>();
        
        for (Pelicula pelicula : peliculas) {
            if (usuario.getPeliculasVistas().contains(pelicula.getTitulo())) {
                continue;
            }
            
            if (usuario.getGenerosPreferidos().contains(pelicula.getGenero())) {
                recomendaciones.add(pelicula);
            }
        }
        
        recomendaciones.sort((p1, p2) -> Double.compare(p2.getCalificacion(), p1.getCalificacion()));
        
        return recomendaciones.size() > 5 ? recomendaciones.subList(0, 5) : recomendaciones;
    }
}