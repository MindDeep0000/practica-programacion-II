package Laboratorio5.agregacion;

public class Autor {

    private String nacionalidad;
    private String nombre;

    public Autor(String nombre, String nacionalidad) {
        this.nacionalidad = nacionalidad;
        this.nombre = nombre;
    }

    public void mostrarInfo() {
        System.out.println("nombre: " + this.nombre + " nacionalidad: " + this.nacionalidad);
    }
}
