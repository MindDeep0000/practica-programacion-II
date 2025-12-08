package Solucion;

import com.google.gson.Gson;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Consulta {

    private int ci;
    private String nombrePaciente;
    private String apellidoCliente;
    private int idMed;
    private int dia;
    private String mes;
    private int anio;

    public Consulta(int ci, String nombrePaciente, String apellidoCliente, int inMed, int dia, String mes, int anio) {
        this.ci = ci;
        this.nombrePaciente = nombrePaciente;
        this.apellidoCliente = apellidoCliente;
        this.idMed = inMed;
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public Consulta() {
        this.ci = -1;
        this.nombrePaciente = "";
        this.apellidoCliente = "";
        this.idMed = -1;
        this.dia = -1;
        this.mes = "";
        this.anio = -1;
    }

    public void alta() {
        String ruta = "C:/Users/ACCESO/Documents/NetBeansProjects/TercerExamen/src/Solucion/archivosConsultas/consulta" + this.ci + ".json";
        Gson gson = new Gson();
        try {
            FileWriter wr = new FileWriter(ruta);
            gson.toJson(this, wr);
            wr.close();
            System.out.println("<- Archivo consulta creado correctamente ->");
        } catch (IOException e) {
            System.out.println("ERROR EN LA CREACION DEL ARCHIVO");
        }
    }

    public void carga(String ruta) {
        Gson gson = new Gson();
        Consulta consul = new Consulta();
        try {
            FileReader r = new FileReader(ruta);
            consul = gson.fromJson(r, Consulta.class);
            this.ci = consul.getCi();
            this.nombrePaciente = consul.getNombrePaciente();
            this.apellidoCliente = consul.getApellidoCliente();
            this.idMed = consul.getIdMed();
            this.dia = consul.getDia();
            this.mes = consul.getMes();
            this.anio = consul.getAnio();
            System.out.println("<- Carga de objeto correcto ->");
            // ir al main para realizar la carga o descarga de datos de atributos
        } catch (FileNotFoundException e) {
            System.out.println("ERROR AL ENCONTRAR EL ARCHIVO");
        }
    }

    public void baja(String ruta) {

        File archivo = new File(ruta);

        if (archivo.exists()) {
            archivo.delete();
        }
    }

    public int getCi() {
        return ci;
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public String getApellidoCliente() {
        return apellidoCliente;
    }

    public int getIdMed() {
        return idMed;
    }

    public int getDia() {
        return dia;
    }

    public String getMes() {
        return mes;
    }

    public int getAnio() {
        return anio;
    }

}
