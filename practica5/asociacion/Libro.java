package Laboratorio5.asociacion;

import Laboratorio5.agregacion.*;

public class Libro {
    /**
     * atributos de la clase libro
     */
    private String titulo;
    private String ISBN;
    /**
     * Clase Pagina como clase interna
     */
    private Pagina paginas;
    // ***********************************************************************************************************************************
    /**
     * clase pagina
     */
    public class Pagina {
        /**
         * atributos de la clase Pagina: numero de pagina y contenido
         */
        private int numPaginas;
        private String contenido;
        /**
         * constructor para inicializar los objetos instanciados
         */
        public Pagina(int nroPaginas, String contenido) {
            this.numPaginas = nroPaginas;
            this.contenido = contenido;
        }

        /**
         * mostrar horario de atencion de la biblioteca
         */
        public void mostrarContenido() {
            System.out.println("nroPaginas = " + this.numPaginas);
            System.out.println(this.contenido + "\n");
        }
    }
    // ***********************************************************************************************************************************

    /**
     * constructor principal de la clase Libro
     */
    public Libro(String titulo, String ISBN, int nroPaginas, String contenido) {
        this.titulo = titulo;
        this.ISBN = ISBN;
        this.paginas = new Pagina(nroPaginas, contenido);
    }

    /**
     * Metodo para mostrar las paginas del libro
     */
    public void leer() {
        this.paginas.mostrarContenido();
    }

    // mostrar todos los datos del libro
    public void mostrarInfo() {
        System.out.println("titulo: " + this.titulo + ", ISBN: " + this.ISBN);
        this.paginas.mostrarContenido();
    }
}
