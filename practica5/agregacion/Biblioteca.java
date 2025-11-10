package Laboratorio5.agregacion;

import java.util.ArrayList;

public class Biblioteca {
    private String nombre; // nombre de la biblioteca
    private ArrayList<Libro> libros = new ArrayList<>(); // lista de libros
    private ArrayList<Autor> autores = new ArrayList<>(); // lista de autores
    private Horario horarios; // horario como clase interna
    // ***********************************************************************************************************************************
    public class Horario { // clase interna Horario
        /** atributos de la clase Horario */
        private int diasDeApertura;
        private int horaApertura;
        private int horaCierre;
        
        /** Contructor principal*/
        public Horario(int diasDeApertura, int horaApertura, int horaCierre) {
            this.diasDeApertura = diasDeApertura;
            this.horaApertura = horaApertura;
            this.horaCierre = horaCierre;
        }
        
        /** mostrar el horario de atencion de la biblioteca */
        public String mostrarHoraio() {
            return "Horario{" + "diasDeApertura=" + diasDeApertura +", horaApertura=" + horaApertura +"AM "+ ", horaCierre=" + horaCierre + "PM"+'}';
        }

    }
    // ***********************************************************************************************************************************
    
    /** constructor principal para la clase Biblioteca que ademas recibe los atributos para el horario de atencion*/
    public Biblioteca(String nombre, int dApertura,int hApertura, int hCierre) {
        this.nombre = nombre;
        this.horarios = new Horario( dApertura, hApertura,hCierre );
    }

    /** agregar un libro a la lista de libros */
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    /** agregar un nuevo autor a la lista de autores*/
    public void agregarAutor(Autor autor) {
        autores.add(autor);
    }

    /** mostrar informacion completa de la bibloteca */
    public void mostrarEstado() {
        System.out.println("*** lista de autores");
        this.mostrarAutores();
        
        System.out.println("\n*** lista de libros");
        this.mostrarLibros();
        
        System.out.print("-------------------------------------------------------------");
        System.out.println("\n*** mostrar horario");
        System.out.println("-------------------------------------------------------------");
        System.out.println(horarios.mostrarHoraio());
        System.out.println("_____________________________________________________________");
    }
    
    /** metodo para mostrar los libros*/
    public void mostrarLibros(){
        int i  = 1;
        for(Libro lb: libros){ // foreach en libros
            System.out.print(i+")");
            lb.mostrarInfo();
            i++;
            System.out.println("* * *");
        }
    }
    
    /** metodo para mostrar todos los autores registrados */
    public void mostrarAutores(){
        int i  = 1;
        for(Autor a: autores){ // foreach en autores
            System.out.print(i+")");
            a.mostrarInfo();
            i++;
        }
    }
}
