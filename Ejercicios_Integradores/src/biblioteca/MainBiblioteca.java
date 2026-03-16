package biblioteca;

public class MainBiblioteca {

    public static void main(String[] args) {

        Usuario u1 = new Usuario("Laura");
        Usuario u2 = new Usuario("Carlos");

        Libro libro = new Libro("Cien años de soledad");

        libro.prestar(u1);
        libro.prestar(u2);

        libro.estadoLibro();

        libro.devolver(u2);
        libro.devolver(u1);

        libro.estadoLibro();
    }
}
