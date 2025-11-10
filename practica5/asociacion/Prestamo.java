package Laboratorio5.asociacion;

public class Prestamo {
    private String fechaDePrestamo;
    private String fechaDeDevolucion;
    private Estudiante estudiante;
    private Libro libro;
        
    public Prestamo(String fPrestamo, String fDevolucion, Estudiante est, Libro lb){
        this.fechaDePrestamo = fPrestamo;
        this.fechaDeDevolucion = fDevolucion;
        this.estudiante = est;
        this.libro = lb;
    }
    
    
    public void mostrarInfo(){
        System.out.print("fecha de prestamo: " + this.fechaDePrestamo + " fecha de devolucion: " + this.fechaDeDevolucion + "\n* ");
        this.estudiante.mostrarInfo();
        
    }
}
