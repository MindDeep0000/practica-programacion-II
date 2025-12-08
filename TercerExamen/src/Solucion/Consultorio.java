package Solucion;

import java.io.File;
import java.util.ArrayList;

public class Consultorio {
    private String consultas;
    private String medicos;

    public Consultorio(String consultas, String medicos) {
        this.consultas = consultas;
        this.medicos = medicos;
    }
    
    public void crearMedico(Medico medico){
        medico.alta();
    }
    
    public void crearConsulta(Consulta consulta){
        consulta.alta();
    }
    
    public void eliminarMedico(String nombreX, String apellidoY){
        ArrayList<Medico> fmedicos = new ArrayList<>();
        
        File f = new File(medicos);
        File[] archivos = f.listFiles();
        
        for(File F : archivos){
            
            Medico medico = new Medico();
            
            medico.carga(medicos);
            
            fmedicos.add(medico);
            System.out.println("agregado");
            
        }
        
        for(Medico m : fmedicos){
            if(m.getNombreMed().equals(nombreX) && m.getApellidoMed().equals(apellidoY)){
                m.baja(medicos+"medico"+m.getId());
                eliminarConsultas(consultas, m.getId());
            }
        }
    }
    
    private void eliminarConsultas(String ruta, int ci){
        ArrayList<Consulta> fconsultas = new ArrayList<>();
        
        File f = new File(consultas);
        File[] archivos = f.listFiles();
        
        for(File F : archivos){
            
            Consulta consul = new Consulta();
            
            consul.carga(consultas);
            
            fconsultas.add(consul);
            
        }
        
        for(Consulta b : fconsultas){
            if(b.getIdMed() == ci){
                b.baja(consultas+"consulta"+b.getCi());
            }
        }
        
    }
    
}
