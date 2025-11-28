package sistemarecomendacionpeliculas1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Sistema de Recomendación de Películas
 * Equipo: [Fredd Castellón, Sebastián López, Eminson Álvarez, Harold Burgos]
 */
public class SistemaRecomendacionPeliculas1 {
    
    // Variables globales
    static List<Pelicula> peliculas = new ArrayList<>();
    static List<Usuario> usuarios = new ArrayList<>();
    static Usuario usuarioActual = null;
    static Recomendador recomendador;
    
    // GUI Components
    static JFrame frame;
    static JPanel mainPanel;
    static CardLayout cardLayout;
    
    public static void main(String[] args) {
        inicializarDatos();
        crearInterfaz();
    }
    
    static void inicializarDatos() {
        // Inicializar películas
        peliculas.add(new Pelicula("El Padrino", "Drama", "Francis Ford Coppola", 1972, 9.2));
        peliculas.add(new Pelicula("Pulp Fiction", "Crimen", "Quentin Tarantino", 1994, 8.9));
        peliculas.add(new Pelicula("El Señor de los Anillos", "Fantasia", "Peter Jackson", 2001, 8.8));
        peliculas.add(new Pelicula("Matrix", "Ciencia Ficción", "Hermanas Wachowski", 1999, 8.7));
        peliculas.add(new Pelicula("Forrest Gump", "Drama", "Robert Zemeckis", 1994, 8.8));
        peliculas.add(new Pelicula("Star Wars", "Ciencia Ficción", "George Lucas", 1977, 8.6));
        peliculas.add(new Pelicula("El Rey León", "Animación", "Roger Allers", 1994, 8.5));
        peliculas.add(new Pelicula("Titanic", "Romance", "James Cameron", 1997, 7.8));
        peliculas.add(new Pelicula("Jurassic Park", "Aventura", "Steven Spielberg", 1993, 8.1));
        peliculas.add(new Pelicula("Harry Potter", "Fantasia", "Chris Columbus", 2001, 7.6));
        peliculas.add(new Pelicula("John Wick", "Acción", "Chad Stahelski", 2014, 7.4));
        peliculas.add(new Pelicula("Mad Max: Furia en la Carretera", "Acción", "George Miller", 2015, 8.1));
        peliculas.add(new Pelicula("Misión de Imposible", "Acción", "Brian De Palma", 1996, 7.1));
        peliculas.add(new Pelicula("Gladiador", "Acción", "Ridley Scott", 2000, 8.5));
        peliculas.add(new Pelicula("Duro de Matar", "Acción", "John McTiernan", 1988, 8.2));
        peliculas.add(new Pelicula("Cadena Perpetua", "Drama", "Frank Darabont", 1994, 9.3));
        peliculas.add(new Pelicula("La Lista de Schindler", "Drama", "Steven Spielberg", 1993, 8.9));
        peliculas.add(new Pelicula("El Club de la Pelea", "Drama", "David Fincher", 1999, 8.8));
        peliculas.add(new Pelicula("Origen", "Drama", "Christopher Nolan", 2010, 8.8));
        peliculas.add(new Pelicula("El Silencio de los Inocentes", "Drama", "Jonathan Demme", 1991, 8.6));
        peliculas.add(new Pelicula("Superbad", "Comedia", "Greg Mottola", 2007, 7.6));
        peliculas.add(new Pelicula("The Hangover", "Comedia", "Todd Phillips", 2009, 7.7));
        peliculas.add(new Pelicula("Scary Movie", "Comedia", "Keenen Ivory Wayans", 2000, 6.2));
        peliculas.add(new Pelicula("Mean Girls", "Comedia", "Mark Waters", 2004, 7.1));
        peliculas.add(new Pelicula("Zoolander", "Comedia", "Ben Stiller", 2001, 6.5));
        peliculas.add(new Pelicula("Blade Runner 2049", "Ciencia Ficción", "Denis Villeneuve", 2017, 8.0));
        peliculas.add(new Pelicula("Interestelar", "Ciencia Ficción", "Christopher Nolan", 2014, 8.6));
        peliculas.add(new Pelicula("Avatar", "Ciencia Ficción", "James Cameron", 2009, 7.8));
        peliculas.add(new Pelicula("Distrito 9", "Ciencia Ficción", "Neill Blomkamp", 2009, 7.9));
        peliculas.add(new Pelicula("El Quinto Elemento", "Ciencia Ficción", "Luc Besson", 1997, 7.6));
        peliculas.add(new Pelicula("El Laberinto del Fauno", "Fantasia", "Guillermo del Toro", 2006, 8.2));
        peliculas.add(new Pelicula("Las Crónicas de Narnia", "Fantasia", "Andrew Adamson", 2005, 6.9));
        peliculas.add(new Pelicula("Stardust", "Fantasia", "Matthew Vaughn", 2007, 7.6));
        peliculas.add(new Pelicula("Willow", "Fantasia", "Ron Howard", 1988, 7.3));
        peliculas.add(new Pelicula("La Historia Sin Fin", "Fantasia", "Wolfgang Petersen", 1984, 7.4));
        peliculas.add(new Pelicula("El Exorcista", "Terror", "William Friedkin", 1973, 8.0));
        peliculas.add(new Pelicula("El Resplandor", "Terror", "Stanley Kubrick", 1980, 8.4));
        peliculas.add(new Pelicula("Saw", "Terror", "James Wan", 2004, 7.6));
        peliculas.add(new Pelicula("Actividad Paranormal", "Terror", "Oren Peli", 2007, 6.3));
        peliculas.add(new Pelicula("El Conjuro", "Terror", "James Wan", 2013, 7.5));
        peliculas.add(new Pelicula("Diario de una Pasión", "Romance", "Nick Cassavetes", 2004, 7.8));
        peliculas.add(new Pelicula("Love Actually", "Romance", "Richard Curtis", 2003, 7.6));
        peliculas.add(new Pelicula("Pretty Woman", "Romance", "Garry Marshall", 1990, 7.0));
        peliculas.add(new Pelicula("Lo que el Viento se Llevó", "Romance", "Victor Fleming", 1939, 8.1));
        peliculas.add(new Pelicula("Casablanca", "Romance", "Michael Curtiz", 1942, 8.5));
        peliculas.add(new Pelicula("Buenos Muchachos", "Crimen", "Martin Scorsese", 1990, 8.7));
        peliculas.add(new Pelicula("Seven", "Crimen", "David Fincher", 1995, 8.6));
        peliculas.add(new Pelicula("Heat", "Crimen", "Michael Mann", 1995, 8.3));
        peliculas.add(new Pelicula("Ciudad de Dios", "Crimen", "Fernando Meirelles", 2002, 8.6));
        peliculas.add(new Pelicula("Sin City", "Crimen", "Frank Miller", 2005, 8.0));
        peliculas.add(new Pelicula("Indiana Jones", "Aventura", "Steven Spielberg", 1981, 8.4));
        peliculas.add(new Pelicula("Piratas del Caribe", "Aventura", "Gore Verbinski", 2003, 8.0));
        peliculas.add(new Pelicula("Jumanji", "Aventura", "Joe Johnston", 1995, 7.0));
        peliculas.add(new Pelicula("La Momia", "Aventura", "Stephen Sommers", 1999, 7.0));
        peliculas.add(new Pelicula("Goonies", "Aventura", "Richard Donner", 1985, 7.7));
        peliculas.add(new Pelicula("Toy Story", "Animación", "John Lasseter", 1995, 8.3));
        peliculas.add(new Pelicula("Buscando a Nemo", "Animación", "Andrew Stanton", 2003, 8.1));
        peliculas.add(new Pelicula("Shrek", "Animación", "Andrew Adamson", 2001, 7.8));
        peliculas.add(new Pelicula("Frozen", "Animación", "Chris Buck", 2013, 7.4));
        peliculas.add(new Pelicula("Spider-Man: Into the Spider-Verse", "Animación", "Bob Persichetti", 2018, 8.4));
        
        recomendador = new Recomendador(peliculas);
        
        // Cargar datos guardados
        cargarDatos();
    }
    
    static void crearInterfaz() {
        frame = new JFrame("Sistema de Recomendación de Películas");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Crear paneles
        mainPanel.add(crearPanelInicio(), "INICIO");
        mainPanel.add(crearPanelRegistro(), "REGISTRO");
        mainPanel.add(crearPanelUsuario(), "USUARIO");
        mainPanel.add(crearPanelPeliculas(), "PELICULAS");
        mainPanel.add(crearPanelRecomendaciones(), "RECOMENDACIONES");
        
        frame.add(mainPanel);
        frame.setVisible(true);
    }
    
    static JPanel crearPanelInicio() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JLabel titulo = new JLabel("Sistema de Recomendación de Películas", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(titulo, BorderLayout.NORTH);
        
        JPanel botonesPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        
        JButton btnRegistrar = new JButton("Registrar Usuario");
        JButton btnIniciarSesion = new JButton("Iniciar Sesión");
        JButton btnVerPeliculas = new JButton("Ver Películas");
        JButton btnSalir = new JButton("Salir");
        
        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "REGISTRO");
            }
        });
        
        btnIniciarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (usuarios.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "No hay usuarios registrados");
                } else {
                    String[] nombres = new String[usuarios.size()];
                    for (int i = 0; i < usuarios.size(); i++) {
                        nombres[i] = usuarios.get(i).getNombre();
                    }
                    String seleccion = (String) JOptionPane.showInputDialog(frame, 
                        "Selecciona un usuario:", "Iniciar Sesión", 
                        JOptionPane.QUESTION_MESSAGE, null, nombres, nombres[0]);
                    
                    if (seleccion != null) {
                        for (Usuario usuario : usuarios) {
                            if (usuario.getNombre().equals(seleccion)) {
                                usuarioActual = usuario;
                                break;
                            }
                        }
                        cardLayout.show(mainPanel, "USUARIO");
                        actualizarPanelUsuario();
                    }
                }
            }
        });
        
        btnVerPeliculas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "PELICULAS");
                actualizarListaPeliculas();
            }
        });
        
        btnSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                guardarDatos();
                System.exit(0);
            }
        });
        
        botonesPanel.add(btnRegistrar);
        botonesPanel.add(btnIniciarSesion);
        botonesPanel.add(btnVerPeliculas);
        botonesPanel.add(btnSalir);
        
        panel.add(botonesPanel, BorderLayout.CENTER);
        return panel;
    }
    
    static JPanel crearPanelRegistro() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JLabel titulo = new JLabel("Registro de Usuario", JLabel.CENTER);
        panel.add(titulo, BorderLayout.NORTH);
        
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        
        JLabel lblNombre = new JLabel("Nombre:");
        JTextField txtNombre = new JTextField();
        
        JLabel lblGeneros = new JLabel("Géneros Preferidos:");
        JPanel generosPanel = new JPanel(new GridLayout(2, 5));
        
        String[] generos = {"Acción", "Drama", "Comedia", "Ciencia Ficción", "Fantasia", 
                           "Terror", "Romance", "Crimen", "Aventura", "Animación"};
        
        java.util.List<JCheckBox> checkboxes = new ArrayList<>();
        for (String genero : generos) {
            JCheckBox cb = new JCheckBox(genero);
            checkboxes.add(cb);
            generosPanel.add(cb);
        }
        
        formPanel.add(lblNombre);
        formPanel.add(txtNombre);
        formPanel.add(lblGeneros);
        formPanel.add(generosPanel);
        
        JButton btnRegistrar = new JButton("Registrar");
        JButton btnVolver = new JButton("Volver");
        
        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText().trim();
                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Ingresa un nombre");
                    return;
                }
                
                Usuario nuevoUsuario = new Usuario(nombre);
                for (JCheckBox cb : checkboxes) {
                    if (cb.isSelected()) {
                        nuevoUsuario.agregarGeneroPreferido(cb.getText());
                    }
                }
                
                usuarios.add(nuevoUsuario);
                usuarioActual = nuevoUsuario;
                
                JOptionPane.showMessageDialog(frame, "Usuario registrado exitosamente!");
                cardLayout.show(mainPanel, "USUARIO");
                actualizarPanelUsuario();
            }
        });
        
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "INICIO");
            }
        });
        
        JPanel botonesPanel = new JPanel();
        botonesPanel.add(btnRegistrar);
        botonesPanel.add(btnVolver);
        
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(botonesPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    static JPanel crearPanelUsuario() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JLabel titulo = new JLabel("Panel de Usuario", JLabel.CENTER);
        panel.add(titulo, BorderLayout.NORTH);
        
        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        panel.add(new JScrollPane(infoArea), BorderLayout.CENTER);
        
        JPanel botonesPanel = new JPanel();
        
        JButton btnRecomendaciones = new JButton("Obtener Recomendaciones");
        JButton btnPeliculas = new JButton("Ver Películas");
        JButton btnCerrarSesion = new JButton("Cerrar Sesión");
        
        btnRecomendaciones.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (usuarioActual != null) {
                    cardLayout.show(mainPanel, "RECOMENDACIONES");
                    actualizarPanelRecomendaciones();
                }
            }
        });
        
        btnPeliculas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "PELICULAS");
                actualizarListaPeliculas();
            }
        });
        
        btnCerrarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                usuarioActual = null;
                cardLayout.show(mainPanel, "INICIO");
            }
        });
        
        botonesPanel.add(btnRecomendaciones);
        botonesPanel.add(btnPeliculas);
        botonesPanel.add(btnCerrarSesion);
        
        panel.add(botonesPanel, BorderLayout.SOUTH);
        return panel;
    }
    
    static JPanel crearPanelPeliculas() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JLabel titulo = new JLabel("Catálogo de Películas", JLabel.CENTER);
        panel.add(titulo, BorderLayout.NORTH);
        
        JTextArea peliculasArea = new JTextArea();
        peliculasArea.setEditable(false);
        panel.add(new JScrollPane(peliculasArea), BorderLayout.CENTER);
        
        JPanel botonesPanel = new JPanel();
        
        JButton btnVolver = new JButton("Volver");
        JButton btnMarcarVista = new JButton("Marcar como Vista");
        
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (usuarioActual != null) {
                    cardLayout.show(mainPanel, "USUARIO");
                } else {
                    cardLayout.show(mainPanel, "INICIO");
                }
            }
        });
        
        btnMarcarVista.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (usuarioActual == null) {
                    JOptionPane.showMessageDialog(frame, "Debes iniciar sesión primero");
                    return;
                }
                
                String[] titulos = new String[peliculas.size()];
                for (int i = 0; i < peliculas.size(); i++) {
                    titulos[i] = peliculas.get(i).getTitulo();
                }
                
                String seleccion = (String) JOptionPane.showInputDialog(frame,
                    "Selecciona una película para marcar como vista:",
                    "Marcar como Vista",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    titulos,
                    titulos[0]);
                
                if (seleccion != null) {
                    usuarioActual.agregarPeliculaVista(seleccion);
                    JOptionPane.showMessageDialog(frame, "Película marcada como vista: " + seleccion);
                    guardarDatos();
                }
            }
        });
        
        botonesPanel.add(btnVolver);
        botonesPanel.add(btnMarcarVista);
        
        panel.add(botonesPanel, BorderLayout.SOUTH);
        return panel;
    }
    
    static JPanel crearPanelRecomendaciones() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JLabel titulo = new JLabel("Recomendaciones para Ti", JLabel.CENTER);
        panel.add(titulo, BorderLayout.NORTH);
        
        JTextArea recomendacionesArea = new JTextArea();
        recomendacionesArea.setEditable(false);
        panel.add(new JScrollPane(recomendacionesArea), BorderLayout.CENTER);
        
        JButton btnVolver = new JButton("Volver");
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "USUARIO");
            }
        });
        
        panel.add(btnVolver, BorderLayout.SOUTH);
        return panel;
    }
    
    static void actualizarPanelUsuario() {
        if (usuarioActual != null) {
            JPanel usuarioPanel = (JPanel) mainPanel.getComponent(2);
            Component[] comps = usuarioPanel.getComponents();
            for (Component comp : comps) {
                if (comp instanceof JScrollPane) {
                    JScrollPane scroll = (JScrollPane) comp;
                    JTextArea area = (JTextArea) scroll.getViewport().getView();
                    area.setText("Usuario: " + usuarioActual.getNombre() + "\n\n");
                    area.append("Géneros Preferidos: " + usuarioActual.getGenerosPreferidos() + "\n\n");
                    area.append("Películas Vistas: " + usuarioActual.getPeliculasVistas());
                }
            }
        }
    }
    
    static void actualizarListaPeliculas() {
        JPanel peliculasPanel = (JPanel) mainPanel.getComponent(3);
        Component[] comps = peliculasPanel.getComponents();
        for (Component comp : comps) {
            if (comp instanceof JScrollPane) {
                JScrollPane scroll = (JScrollPane) comp;
                JTextArea area = (JTextArea) scroll.getViewport().getView();
                StringBuilder sb = new StringBuilder();
                for (Pelicula pelicula : peliculas) {
                    sb.append(pelicula.toString()).append("\n\n");
                }
                area.setText(sb.toString());
            }
        }
    }
    
    static void actualizarPanelRecomendaciones() {
        if (usuarioActual != null) {
            List<Pelicula> recomendaciones = recomendador.generarRecomendaciones(usuarioActual);
            JPanel recomendacionesPanel = (JPanel) mainPanel.getComponent(4);
            Component[] comps = recomendacionesPanel.getComponents();
            for (Component comp : comps) {
                if (comp instanceof JScrollPane) {
                    JScrollPane scroll = (JScrollPane) comp;
                    JTextArea area = (JTextArea) scroll.getViewport().getView();
                    if (recomendaciones.isEmpty()) {
                        area.setText("No hay recomendaciones disponibles.\n" +
                                   "Puede que ya hayas visto todas las películas de tus géneros preferidos.");
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Basado en tus preferencias, te recomendamos:\n\n");
                        for (Pelicula pelicula : recomendaciones) {
                            sb.append("• ").append(pelicula.toString()).append("\n\n");
                        }
                        area.setText(sb.toString());
                    }
                }
            }
        }
    }
    
    // Manejo de archivos
    static void guardarDatos() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("usuarios.dat"))) {
            oos.writeObject(usuarios);
        } catch (IOException e) {
            System.out.println("Error al guardar usuarios: " + e.getMessage());
        }
        
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("peliculas.dat"))) {
            oos.writeObject(peliculas);
        } catch (IOException e) {
            System.out.println("Error al guardar películas: " + e.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    static void cargarDatos() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("usuarios.dat"))) {
            usuarios = (List<Usuario>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró archivo de usuarios, se creará uno nuevo");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar usuarios: " + e.getMessage());
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("peliculas.dat"))) {
            peliculas = (List<Pelicula>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró archivo de películas, se usarán las predeterminadas");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar películas: " + e.getMessage());
        }
    }
}