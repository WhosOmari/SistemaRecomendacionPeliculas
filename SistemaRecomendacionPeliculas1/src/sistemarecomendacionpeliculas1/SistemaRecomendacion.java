package sistemarecomendacionpeliculas1;

import java.util.List;

/**
 * Interfaz para el sistema de recomendaciones
 * Equipo: [Fredd Castellón, Sebastián López, Eminson Álvarez, Harold Burgos]
 */
public interface SistemaRecomendacion {
    List<Pelicula> generarRecomendaciones(Usuario usuario);
}