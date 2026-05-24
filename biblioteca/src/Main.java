import java.util.Scanner;
import java.time.LocalDate;
import java.util.ArrayList;
class Libro {
    private String isbn;
    private String nombre;
    private boolean disponible;
    public Libro(String isbn, String nombre) {
        this.isbn = isbn;
        this.nombre = nombre;
        this.disponible = true;
    }
    public void mostrarInfo() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Nombre: " + nombre);
        System.out.println("Disponible: " + disponible);
    }
    public boolean esDisponible() {
        return disponible;
    }
    public void cambiarDisponibilidad(boolean disponible) {
        this.disponible = disponible;
    }
    public String getIsbn() {
        return isbn;
    }
}
public class Main{
    static ArrayList<Libro> catalogo = new ArrayList<>();
    public static Libro consultarLibro(String isbn) {
        for (Libro libro : catalogo) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }
    public static void consultarLibros() {
        if (catalogo.isEmpty()) {
            System.out.println("No hay libros registrados.");
        }
        else {
            for (Libro libro : catalogo) {
                libro.mostrarInfo();
                System.out.println("---------------------");
            }
        }
    }
    public static void prestarLibro(String isbn) {
        Libro libro = consultarLibro(isbn);
        if (libro != null) {
            if (libro.esDisponible()) {
                libro.cambiarDisponibilidad(false);
                System.out.println("Libro prestado correctamente.");
            }
            else {
                System.out.println("El libro no está disponible.");
            }
        }
        else {
            System.out.println("Libro no encontrado.");
        }
    }
    public static void devolverLibro(String isbn, LocalDate fechaLimite) {
        Libro libro = consultarLibro(isbn);
        if (libro != null) {
            libro.cambiarDisponibilidad(true);
            if (fechaLimite.isBefore(LocalDate.now())) {
                aplicarMulta();
            }
            System.out.println("Libro devuelto correctamente.");
        }
        else {
            System.out.println("Libro no encontrado.");
        }
    }
    public static void aplicarMulta() {
        System.out.println("MULTA POR RETRASO");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        catalogo.add(new Libro("1", "Java"));
        catalogo.add(new Libro("2", "POO"));
        catalogo.add(new Libro("3", "Base de Datos"));
        int opcion = 0;
        while (opcion != 5) {
            System.out.println("\n===== BIBLIOTECA =====");
            System.out.println("1. Consultar libros");
            System.out.println("2. Ver disponibilidad");
            System.out.println("3. Prestar libro");
            System.out.println("4. Devolver libro");
            System.out.println("5. Salir");
            System.out.print("Selecciona una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    consultarLibros();
                    break;
                case 2:
                    System.out.print("Ingresa ISBN: ");
                    String isbnConsulta = sc.nextLine();
                    Libro libroConsulta = consultarLibro(isbnConsulta);
                    if (libroConsulta != null) {
                        System.out.println("Disponible: " + libroConsulta.esDisponible());
                    }
                    else {
                        System.out.println("Libro no encontrado.");
                    }
                    break;
                case 3:
                    System.out.print("Ingresa ISBN: ");
                    String isbnPrestamo = sc.nextLine();
                    prestarLibro(isbnPrestamo);
                    break;
                case 4:
                    System.out.print("Ingresa ISBN: ");
                    String isbnDevolucion = sc.nextLine();
                    System.out.print("Ingresa fecha límite (AAAA-MM-DD): ");
                    String fecha = sc.nextLine();
                    LocalDate fechaLimite = LocalDate.parse(fecha);
                    devolverLibro(isbnDevolucion, fechaLimite);
                    break;
                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }
}