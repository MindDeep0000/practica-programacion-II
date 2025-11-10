package Laboratorio5.asociacion;

import java.util.ArrayList;

public class Biblioteca {

    private String nombre; // nombre de la biblioteca
    private ArrayList<Libro> libros = new ArrayList<>(); // lista de libros
    private ArrayList<Autor> autores = new ArrayList<>(); // lista de autores
    private ArrayList<Prestamo> prestamos = new ArrayList<>(); // lista de prestamos    
    private Horario horarios; // horario como clase interna
    // ***********************************************************************************************************************************

    public class Horario { // clase interna Horario

        /**
         * atributos de la clase Horario
         */
        private int diasDeApertura;
        private int horaApertura;
        private int horaCierre;

        /**
         * Contructor principal
         */
        public Horario(int diasDeApertura, int horaApertura, int horaCierre) {
            this.diasDeApertura = diasDeApertura;
            this.horaApertura = horaApertura;
            this.horaCierre = horaCierre;
        }

        /**
         * mostrar el horario de atencion de la biblioteca
         */
        public String mostrarHoraio() {
            return "Horario{" + "diasDeApertura=" + diasDeApertura + ", horaApertura=" + horaApertura + "AM " + ", horaCierre=" + horaCierre + "PM" + '}';
        }
    }

    // ***********************************************************************************************************************************
    /**
     * constructor principal para la clase Biblioteca que ademas recibe los
     * atributos para el horario de atencion
     */
    public Biblioteca(String nombre, int dApertura, int hApertura, int hCierre) {
        this.nombre = nombre;
        this.horarios = new Horario(dApertura, hApertura, hCierre);
    }

    /**
     * agregar un libro a la lista de libros
     */
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    /**
     * agregar un nuevo autor a la lista de autores
     */
    public void agregarAutor(Autor autor) {
        autores.add(autor);
    }

    /**
     * agregar un nuevo prestamo al diccionario de prestamos
     */
    public void prestarLibro(String fPrestamo, String fDevolucion, Estudiante est, Libro libro) {
        Prestamo prestamoNuevo = new Prestamo(fPrestamo, fDevolucion, est, libro);
        prestamos.add(prestamoNuevo);
        libros.remove(libro);
        System.out.println("\nPRESTAMO REALIZADO CON EXITO\n");
    }

    /**
     * mostrar informacion completa de la bibloteca
     */
    public void mostrarEstado() {
        System.out.println("*** lista de autores");
        this.mostrarAutores();
        System.out.println("");

        System.out.println("*** lista de libros");
        this.mostrarLibros();
        System.out.println("");

        System.out.println("*** lista de prestamos");

        this.mostrarPrestamos();
        System.out.println("");

        System.out.println("*** mostrar horario");
        System.out.println("-------------------------------------------------------");
        if (horarios != null) {
            System.out.println(horarios.mostrarHoraio());
        } else {
            System.out.println("El horario ya no existe");
        }
        System.out.println("_______________________________________________________");
    }

    /**
     * metodo para mostrar los libros
     */
    public void mostrarLibros() {
        int i = 1;
        for (Libro lb : libros) {
            System.out.print(i + ")");
            lb.mostrarInfo();
            i++;
            System.out.println("* * *");
        }
    }

    /**
     * metodo para mostrar todos los autores registrados
     */
    public void mostrarAutores() {
        int i = 1;
        for (Autor a : autores) {
            System.out.print(i + ")");
            a.mostrarInfo();
            i++;
        }
    }

    /**
     * mostrar todos los prestamos por estudiante y libro
     */
    public void mostrarPrestamos() {
        if (prestamos != null) {
            int i = 1;
            for (Prestamo p : prestamos) {
                System.out.print(i + ")");
                p.mostrarInfo();
                i++;
            }
        }else{
            System.out.println("no existe la lista de prestamos");
        }
    }

    /**
     * metodo para eliminar los prestamos
     */
    public void cerrarBiblioteca() {
        System.out.println("la biblioteca se ha cerrado");
        prestamos.clear();
        // liberar la memoria de estos objetos
        prestamos = null;
        horarios = null;
        // llamar al recolector de basura
        System.gc();

    }
}
