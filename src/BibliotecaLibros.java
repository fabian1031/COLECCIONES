import java.util.HashSet;

public class BibliotecaLibros {
    private HashSet<String> libros = new HashSet<>();

    public void agregarLibro(String titulo) {
        boolean agregado = libros.add(titulo);
        if (agregado) {
            System.out.println("libro agregado: " + titulo);
        } else {
            System.out.println("el libro ya existe: " + titulo);
        }
    }

    public void mostrarLibros() {
        System.out.println("==Libros disponibles==");
        for (String libro : libros) {
            System.out.println("• " + libro);
        }
    }

    public void verificarLibro(String titulo) {
        if (libros.contains(titulo)) {
            System.out.println("disponible: " + titulo);
        } else {
            System.out.println("no esta disponible: " + titulo);
        }
    }

    public int totalLibros() {
        return libros.size();
    }

    public static void main(String[] args) {
        BibliotecaLibros biblioteca = new BibliotecaLibros();

        biblioteca.agregarLibro("la cancion de aquiles");
        biblioteca.agregarLibro("tulipanes de marte");
        biblioteca.agregarLibro("la cancion de aquiles");

        biblioteca.mostrarLibros();

        biblioteca.verificarLibro("tulipanes de marte");
        biblioteca.verificarLibro("cazadores de sombras");

        System.out.println("Total libros unicos: " + biblioteca.totalLibros());
    }
}