/**
 * Clase que representa una actividad con tiempo de inicio y fin
 */
public class Actividad implements Comparable<Actividad> {
    private String nombre;
    private int inicio;
    private int fin;
    
    /**
     * Constructor de la clase Actividad
     * @param nombre Nombre de la actividad
     * @param inicio Tiempo de inicio
     * @param fin Tiempo de finalización
     */
    public Actividad(String nombre, int inicio, int fin) {
        this.nombre = nombre;
        this.inicio = inicio;
        this.fin = fin;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getInicio() {
        return inicio;
    }
    
    public int getFin() {
        return fin;
    }
    
    /**
     * Compara actividades por tiempo de finalización (para ordenamiento)
     */
    @Override
    public int compareTo(Actividad otra) {
        return Integer.compare(this.fin, otra.fin);
    }
    
    /**
     * Verifica si esta actividad es compatible con otra
     * (no se solapan en el tiempo)
     */
    public boolean esCompatibleCon(Actividad otra) {
        return this.fin <= otra.inicio || otra.fin <= this.inicio;
    }
    
    @Override
    public String toString() {
        return String.format("%s [%d, %d]", nombre, inicio, fin);
    }
}

