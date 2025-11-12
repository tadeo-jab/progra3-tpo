import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Algoritmo de Selección de Actividades
 * Implementación usando Algoritmo Greedy (Voraz)
 * Complejidad: O(n log n)
 * 
 * Problema: Dado un conjunto de actividades con tiempos de inicio y fin,
 * seleccionar el máximo número de actividades que no se solapen.
 */
public class SeleccionActividadesX {
    
    /**
     * Selecciona el máximo número de actividades compatibles usando enfoque greedy
     * Estrategia: Seleccionar siempre la actividad que termine primero
     * 
     * @param actividades Lista de actividades disponibles
     * @return Lista de actividades seleccionadas (máximo número sin solapamiento)
     */
    public static List<Actividad> seleccionarActividades(List<Actividad> actividades) {
        if (actividades == null || actividades.isEmpty()) {
            return new ArrayList<>();
        }
        
        // Paso 1: Ordenar actividades por tiempo de finalización (O(n log n))
        List<Actividad> actividadesOrdenadas = new ArrayList<>(actividades);
        Collections.sort(actividadesOrdenadas);
        
        // Paso 2: Seleccionar actividades usando estrategia greedy
        List<Actividad> seleccionadas = new ArrayList<>();
        
        // Siempre seleccionamos la primera actividad (la que termina primero)
        seleccionadas.add(actividadesOrdenadas.get(0));
        Actividad ultimaSeleccionada = actividadesOrdenadas.get(0);
        
        // Para cada actividad restante
        for (int i = 1; i < actividadesOrdenadas.size(); i++) {
            Actividad actual = actividadesOrdenadas.get(i);
            
            // Si la actividad actual no se solapa con la última seleccionada
            if (actual.getInicio() >= ultimaSeleccionada.getFin()) {
                seleccionadas.add(actual);
                ultimaSeleccionada = actual;
            }
        }
        
        return seleccionadas;
    }
    
    /**
     * Versión alternativa: encuentra todas las soluciones posibles (fuerza bruta)
     * Solo útil para conjuntos pequeños de actividades
     * Complejidad: O(2^n)
     */
    public static List<Actividad> seleccionarActividadesFuerzaBruta(List<Actividad> actividades) {
        List<Actividad> mejorSolucion = new ArrayList<>();
        encontrarMejorCombinacion(actividades, new ArrayList<>(), 0, mejorSolucion);
        return mejorSolucion;
    }
    
    private static void encontrarMejorCombinacion(
            List<Actividad> actividades,
            List<Actividad> actual,
            int indice,
            List<Actividad> mejor) {
        
        // Si llegamos al final
        if (indice == actividades.size()) {
            if (actual.size() > mejor.size()) {
                mejor.clear();
                mejor.addAll(actual);
            }
            return;
        }
        
        // Verificar si podemos agregar la actividad actual
        Actividad candidata = actividades.get(indice);
        boolean compatible = true;
        
        for (Actividad a : actual) {
            if (!a.esCompatibleCon(candidata)) {
                compatible = false;
                break;
            }
        }
        
        // Rama 1: Incluir la actividad actual (si es compatible)
        if (compatible) {
            actual.add(candidata);
            encontrarMejorCombinacion(actividades, actual, indice + 1, mejor);
            actual.remove(actual.size() - 1);
        }
        
        // Rama 2: No incluir la actividad actual
        encontrarMejorCombinacion(actividades, actual, indice + 1, mejor);
    }
    
    /**
     * Imprime el resultado de la selección de actividades
     */
    public static void imprimirResultado(List<Actividad> actividades, List<Actividad> seleccionadas) {
        System.out.println("\nActividades disponibles:");
        for (int i = 0; i < actividades.size(); i++) {
            System.out.printf("  %d. %s\n", i + 1, actividades.get(i));
        }
        
        System.out.println("\nActividades seleccionadas: " + seleccionadas.size());
        for (int i = 0; i < seleccionadas.size(); i++) {
            System.out.printf("  %d. %s\n", i + 1, seleccionadas.get(i));
        }
        
        // Visualización temporal
        System.out.println("\nVisualización temporal:");
        visualizarLineasTiempo(seleccionadas);
    }
    
    /**
     * Crea una visualización simple de las actividades seleccionadas
     */
    private static void visualizarLineasTiempo(List<Actividad> actividades) {
        if (actividades.isEmpty()) return;
        
        int maxTiempo = 0;
        for (Actividad a : actividades) {
            maxTiempo = Math.max(maxTiempo, a.getFin());
        }
        
        for (Actividad a : actividades) {
            System.out.printf("  %-10s ", a.getNombre());
            
            // Espacios antes del inicio
            for (int i = 0; i < a.getInicio(); i++) {
                System.out.print(" ");
            }
            
            // Barra de la actividad
            for (int i = a.getInicio(); i < a.getFin(); i++) {
                System.out.print("█");
            }
            
            System.out.printf(" [%d-%d]\n", a.getInicio(), a.getFin());
        }
    }
    
    /**
     * Función principal con ejemplos de uso
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("ALGORITMO DE SELECCIÓN DE ACTIVIDADES");
        System.out.println("Algoritmo Greedy (Voraz) - O(n log n)");
        System.out.println("=".repeat(70));
        
        // Ejemplo 1: Caso clásico
        System.out.println("\n--- Ejemplo 1: Salón de conferencias ---");
        List<Actividad> actividades1 = new ArrayList<>();
        actividades1.add(new Actividad("Conferencia A", 1, 4));
        actividades1.add(new Actividad("Conferencia B", 3, 5));
        actividades1.add(new Actividad("Conferencia C", 0, 6));
        actividades1.add(new Actividad("Conferencia D", 5, 7));
        actividades1.add(new Actividad("Conferencia E", 8, 9));
        actividades1.add(new Actividad("Conferencia F", 5, 9));
        
        List<Actividad> resultado1 = seleccionarActividades(actividades1);
        imprimirResultado(actividades1, resultado1);
        
        // Ejemplo 2: Horario de clases
        System.out.println("\n" + "=".repeat(70));
        System.out.println("\n--- Ejemplo 2: Horario de clases ---");
        List<Actividad> actividades2 = new ArrayList<>();
        actividades2.add(new Actividad("Matemáticas", 9, 10));
        actividades2.add(new Actividad("Física", 9, 11));
        actividades2.add(new Actividad("Química", 10, 12));
        actividades2.add(new Actividad("Historia", 11, 13));
        actividades2.add(new Actividad("Literatura", 12, 14));
        actividades2.add(new Actividad("Arte", 13, 15));
        actividades2.add(new Actividad("Música", 14, 16));
        
        List<Actividad> resultado2 = seleccionarActividades(actividades2);
        imprimirResultado(actividades2, resultado2);
        
        // Ejemplo 3: Comparación con fuerza bruta
        System.out.println("\n" + "=".repeat(70));
        System.out.println("\n--- Ejemplo 3: Comparación de algoritmos ---");
        List<Actividad> actividades3 = new ArrayList<>();
        actividades3.add(new Actividad("A", 1, 3));
        actividades3.add(new Actividad("B", 2, 4));
        actividades3.add(new Actividad("C", 3, 5));
        actividades3.add(new Actividad("D", 4, 6));
        
        System.out.println("\nSolución Greedy:");
        List<Actividad> greedy = seleccionarActividades(actividades3);
        for (Actividad a : greedy) {
            System.out.println("  " + a);
        }
        
        System.out.println("\nSolución Fuerza Bruta:");
        List<Actividad> fuerzaBruta = seleccionarActividadesFuerzaBruta(actividades3);
        for (Actividad a : fuerzaBruta) {
            System.out.println("  " + a);
        }
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("\n✓ El algoritmo Greedy garantiza la solución óptima");
        System.out.println("✓ Complejidad: O(n log n) vs O(2^n) de fuerza bruta");
    }
}

