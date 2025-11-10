package Laboratorio5.agregacion;
public class TestAgregacion {
    public static void main(String[] args) {
        // instanciar una biblioteca
        Biblioteca b1 = new Biblioteca("biblioteca informatica", 5, 8, 10);

        // instanciar dos libros
        Libro lb1 = new Libro("El viejo y el vagabundo", "EEDD", 123, "Un viejo andaba por la calle reflexionando sobre ....");
        Libro lb2 = new Libro("La criatura del pantano", "YTTER", 1000, "Dentro de las alacatarillas vive una es....");
        
        // instanciar un nuevo autor
        Autor a1 = new Autor("Jorge Mujica", "Argentina");
        
        // agregar dos libros y un autor
        b1.agregarLibro(lb1);
        b1.agregarLibro(lb2);
        b1.agregarAutor(a1);
        
        //mostrar el estado actual de la biblioteca
        b1.mostrarEstado();
    }
}
