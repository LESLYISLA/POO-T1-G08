package Caso1;

public class Libro {
    public String titulo; 
    private Autor autor;
    private int anoPublicacion;
    private String isbn; 
    
    private Libro(String titulo, Autor autor, int anoPublicacion) throws IllegalArgumentException {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("ERROR: El título del libro no puede estar vacío.");
        }
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacion = anoPublicacion;
        this.isbn = "N/A";
    }

    public static Libro registrarLibro(String titulo, Autor autor, int anoPublicacion) throws IllegalArgumentException {
        return new Libro(titulo, autor, anoPublicacion);
    }
    
    public static Libro registrarLibro(String titulo, Autor autor, int anoPublicacion, String isbn) throws IllegalArgumentException {
        Libro libro = new Libro(titulo, autor, anoPublicacion);
        libro.isbn = isbn;
        return libro;
    }

    public void mostrarInformacion() {
        System.out.println("Título: " + this.titulo);
        System.out.println("Autor: " + this.autor.toString());
        System.out.println("Año de Publicación: " + this.anoPublicacion);
        System.out.println("ISBN: " + this.isbn);
    }
}