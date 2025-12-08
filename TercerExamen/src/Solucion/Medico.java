package Solucion;

import com.google.gson.Gson;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Medico {
    private int id;
    private String nombreMed;
    private String apellidoMed;
    private int aniosExperiencia;

    public Medico(int id, String nombreMed, String apellidoMed, int aniosExperiencia) {
        this.id = id;
        this.nombreMed = nombreMed;
        this.apellidoMed = apellidoMed;
        this.aniosExperiencia = aniosExperiencia;
    }

    public Medico() {
        this.id = -1;
        this.nombreMed = "";
        this.apellidoMed = "";
        this.aniosExperiencia = -1;
    }
    
    
    public void alta(){
        String ruta = "C:/Users/ACCESO/Documents/NetBeansProjects/TercerExamen/src/Solucion/archivosMedicos/medico" + this.id + ".json";
        Gson gson = new Gson();
        try{
            
            FileWriter w = new FileWriter(ruta);
            gson.toJson(this, w);
            w.close();
            System.out.println("<- Archivo medico creado correctamente ->");
        }catch(IOException e){
            System.out.println("ERROR EN LA CREACION DEL ARCHIVO");
        }
    }
    
    public void baja(String ruta){
        File archivo = new File(ruta);
        
        if(archivo.exists()){
            archivo.delete();
            System.out.println("<- Medico eliminado correctamente ->");
        }else{
            System.out.println("Archivo no existente");
        }
    }
    
    public void carga(String ruta){
        Gson gson = new Gson();
        Medico med = new Medico();
        try{
            FileReader r = new FileReader(ruta);
            med = gson.fromJson(r, Medico.class);
            this.id = med.getId();
            this.nombreMed = med.getNombreMed();
            this.apellidoMed = med.getApellidoMed();
            this.aniosExperiencia = med.getAniosExperiencia();
            System.out.println("<- Carga de objeto correcto ->");
            // ir al main para realizar la carga o descarga de datos de atributos
        }catch(FileNotFoundException e){
            System.out.println("ERROR AL ENCONTRAR EL ARCHIVO");
        }
    }

    public int getId() {
        return id;
    }

    public String getNombreMed() {
        return nombreMed;
    }

    public String getApellidoMed() {
        return apellidoMed;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }
    
    
    
    
}
