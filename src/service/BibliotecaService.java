package service;

import model.Libro;
import model.Reserva;
import model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class BibliotecaService {

    private List<Libro> catalogo = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();



    // ===== CATÁLOGO =====
    public void agregarLibro(Libro libro) {
        if (libro != null) {
            catalogo.add(libro);
        }
    }

    public boolean eliminarLibro(String isbn) {
        return catalogo.removeIf(l -> l.getIsbn().equals(isbn));
    }

    public Libro buscarPorIsbn(String isbn) {
        for (Libro l : catalogo) {
            if (l.getIsbn().equals(isbn)) {
                return l;
            }
        }
        return null;
    }

    public List<Libro> buscarPorTitulo(String texto) {
        List<Libro> res = new ArrayList<>();
        for (Libro l : catalogo) {
            if (l.getTitulo().toLowerCase().contains(texto.toLowerCase())) {
                res.add(l);
            }
        }
        return res;
    }

    public List<Libro> listarCatalogo() {
        return catalogo;
    }

    // ===== PRÉSTAMOS =====
    public boolean prestarLibro(Usuario usuario, String isbn) {
        if (!validarUsuario(usuario)) return false;

        Libro libro = buscarPorIsbn(isbn);
        if (libro == null || !libro.isDisponible()) return false;

        libro.setDisponible(false);
        return true;
    }

    public boolean devolverLibro(String isbn) {
        Libro libro = buscarPorIsbn(isbn);
        if (libro == null || libro.isDisponible()) return false;

        libro.setDisponible(true);
        return true;
    }

    public boolean reservarLibro(Usuario usuario, Libro libro) {

        // Validación del usuario
        if (usuario == null) {
            System.out.println("Error: el usuario no puede ser nulo.");
            return false;
        }

        if (!validarUsuario(usuario)) {
            System.out.println("Error: usuario no válido.");
            return false;
        }

        // Validación del libro
        if (libro == null) {
            System.out.println("Error: el libro no puede ser nulo.");
            return false;
        }

        if (!libro.isDisponible()) {
            System.out.println("Error: el libro ya está reservado.");
            return false;
        }

        // Comprobación de reservas duplicadas
        for (Reserva r : reservas) {
            if (r.getUsuario().equals(usuario) &&
                r.getLibro().equals(libro)) {
                System.out.println("Error: el usuario ya tiene este libro reservado.");
                return false;
            }
        }

        // Realizar la reserva
        libro.setDisponible(false);
        reservas.add(new Reserva(usuario, libro));

        System.out.println("Reserva realizada correctamente.");
        return true;
    }

    public void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas.");
            return;
        }

        System.out.println("Listado de reservas:");
        for (Reserva r : reservas) {
            System.out.println("- " + r);
        }
    }

    public static boolean validarUsuario(Usuario usuario) {
        return usuario != null && usuario.getNombre() != null;
    }
}
