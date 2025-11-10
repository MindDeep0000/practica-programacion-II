package Laboratorio5.composicion;

// clase testComposicion para ver el comportamiento de la composicion
public class TestComposicion {

    public static void main(String[] args) {
        
        // instanciar una biblioteca
        Biblioteca b1 = new Biblioteca("biblioteca informatica", 5, 8, 10);

        // instanciar dos libros
        Libro lb1 = new Libro("El viejo y el vagabundo", "EEDD", 123, "Un viejo andaba por la calle reflexionando sobre ....");
        Libro lb2 = new Libro("La criatura del pantano", "YTTER", 1000, "Dentro de las alacatarillas vive una es....");

        // mostrar informacion de ambos libros
        lb1.leer();
        lb2.leer();
        
        // mostrar estado de la biblioteca
        b1.mostrarEstado();

    }
}
