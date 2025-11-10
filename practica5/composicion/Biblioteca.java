package Laboratorio5.composicion;

public class Biblioteca {

    private String nombre; // nombre de la biblioteca 
    private Horario horarios; // horario como clase interna
    // ***********************************************************************************************************************************

    public class Horario { // clase interna Horario

        /**
         * atributos de la clase Horario
         */
        private int diasDeApertura;
        private int horaApertura;
        private int horaCierre;

        /**
         * Contructor principal
         */
        public Horario(int diasDeApertura, int horaApertura, int horaCierre) {
            this.diasDeApertura = diasDeApertura;
            this.horaApertura = horaApertura;
            this.horaCierre = horaCierre;
        }

        /**
         * mostrar el horario de atencion de la biblioteca
         */
        public String mostrarHoraio() {
            return "Horario{" + "diasDeApertura=" + diasDeApertura + ", horaApertura=" + horaApertura + "AM " + ", horaCierre=" + horaCierre + "PM" + '}';
        }

    }
    // ***********************************************************************************************************************************
    
    public Biblioteca(String nombre, int dApertura,int hApertura, int hCierre) {
        this.nombre = nombre;
        this.horarios = new Horario( dApertura, hApertura,hCierre );
    }
    public void mostrarEstado() {
        System.out.println("--------------------------------------------------------------");
        System.out.println("*HORARIO*");
        System.out.println("--------------------------------------------------------------");
        System.out.println(horarios.mostrarHoraio());
        System.out.println("______________________________________________________________");
    }
}
