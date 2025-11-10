package Laboratorio5.asociacion;
import Laboratorio5.*;
public class Estudiante {
    private String codigo_estudiante;
    private String nombre;

    public Estudiante(String codigo, String nombre) {
        this.codigo_estudiante = codigo;
        this.nombre = nombre;
    }
    
    public void mostrarInfo(){
        System.out.println("codigo: " + codigo_estudiante + " nombre: " + nombre);
    }
}
