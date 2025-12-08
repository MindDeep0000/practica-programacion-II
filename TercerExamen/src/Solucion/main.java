package Solucion;
public class main {
    public static void main(String[] args) {
        Consultorio consultorio = new Consultorio(
                "C:/Users/ACCESO/Documents/NetBeansProjects/TercerExamen/src/Solucion/archivosConsultas",
                "C:/Users/ACCESO/Documents/NetBeansProjects/TercerExamen/src/Solucion/archivosMedicos");
        
        consultorio.eliminarMedico("Esther", "Quiroga");
        
    }
}
