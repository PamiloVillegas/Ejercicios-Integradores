package biblioteca;

public class Libro {

    private String titulo;
    private boolean prestado;
    private Usuario usuarioActual;

    public Libro(String titulo) {
        this.titulo = titulo;
        this.prestado = false;
    }

    public void prestar(Usuario usuario) {

        if (!prestado) {

            prestado = true;
            usuarioActual = usuario;

            System.out.println("El libro fue prestado a " + usuario.getNombre());

        } else {

            System.out.println("El libro ya está prestado a " + usuarioActual.getNombre());
        }
    }

    public void devolver(Usuario usuario) {

        if (prestado && usuarioActual == usuario) {

            prestado = false;
            usuarioActual = null;

            System.out.println("El libro fue devuelto por " + usuario.getNombre());

        } else {

            System.out.println("Este usuario no tiene el libro.");
        }
    }

    public void estadoLibro() {

        if (prestado) {
            System.out.println("El libro está prestado a " + usuarioActual.getNombre());
        } else {
            System.out.println("El libro está disponible");
        }
    }
}

