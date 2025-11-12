/**
 * Algoritmo de Floyd-Warshall
 * Encuentra los caminos más cortos entre todos los pares de vértices
 * Complejidad: O(V³) donde V es el número de vértices
 * 
 * Utiliza Programación Dinámica para resolver el problema de caminos
 * mínimos en grafos con pesos positivos o negativos (sin ciclos negativos)
 */
public class FloydWarshall {
    
    private static final int INF = Integer.MAX_VALUE / 2; // Infinito (evitamos overflow)
    
    /**
     * Resultado del algoritmo Floyd-Warshall
     */
    public static class Resultado {
        public int[][] distancias;    // Matriz de distancias mínimas
        public int[][] siguiente;     // Matriz para reconstruir caminos
        public boolean tieneCicloNegativo;
        
        public Resultado(int[][] distancias, int[][] siguiente, boolean tieneCicloNegativo) {
            this.distancias = distancias;
            this.siguiente = siguiente;
            this.tieneCicloNegativo = tieneCicloNegativo;
        }
    }
    
    /**
     * Ejecuta el algoritmo de Floyd-Warshall
     * 
     * @param grafo Matriz de adyacencia del grafo
     *              grafo[i][j] = peso de la arista de i a j
     *              Si no hay arista, usar INF
     * @return Resultado con matrices de distancias y siguiente nodo
     */
    public static Resultado ejecutar(int[][] grafo) {
        int n = grafo.length;
        
        // Inicializar matrices de distancias y siguiente nodo
        int[][] dist = new int[n][n];
        int[][] siguiente = new int[n][n];
        
        // Copiar el grafo inicial y configurar matriz siguiente
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dist[i][j] = grafo[i][j];
                
                if (i == j) {
                    siguiente[i][j] = -1;
                } else if (grafo[i][j] != INF) {
                    siguiente[i][j] = j;
                } else {
                    siguiente[i][j] = -1;
                }
            }
        }
        
        // Algoritmo principal: Programación Dinámica
        // Para cada vértice intermedio k
        for (int k = 0; k < n; k++) {
            // Para cada par de vértices (i, j)
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    // Si el camino i -> k -> j es más corto que i -> j
                    if (dist[i][k] != INF && dist[k][j] != INF) {
                        long nuevaDistancia = (long)dist[i][k] + dist[k][j];
                        if (nuevaDistancia < dist[i][j]) {
                            dist[i][j] = (int)nuevaDistancia;
                            siguiente[i][j] = siguiente[i][k];
                        }
                    }
                }
            }
        }
        
        // Detectar ciclos negativos
        boolean tieneCicloNegativo = false;
        for (int i = 0; i < n; i++) {
            if (dist[i][i] < 0) {
                tieneCicloNegativo = true;
                break;
            }
        }
        
        return new Resultado(dist, siguiente, tieneCicloNegativo);
    }
    
    /**
     * Reconstruye el camino más corto entre dos vértices
     * 
     * @param siguiente Matriz siguiente del resultado
     * @param origen Vértice de origen
     * @param destino Vértice de destino
     * @return Lista de vértices que forman el camino (o null si no hay camino)
     */
    public static int[] reconstruirCamino(int[][] siguiente, int origen, int destino) {
        if (siguiente[origen][destino] == -1) {
            return null; // No hay camino
        }
        
        // Contar la longitud del camino
        java.util.List<Integer> camino = new java.util.ArrayList<>();
        int actual = origen;
        
        while (actual != destino) {
            camino.add(actual);
            actual = siguiente[actual][destino];
            
            if (actual == -1) {
                return null; // No hay camino
            }
        }
        camino.add(destino);
        
        // Convertir a array
        return camino.stream().mapToInt(i -> i).toArray();
    }
    
    /**
     * Imprime la matriz de distancias de forma legible
     */
    public static void imprimirMatrizDistancias(int[][] distancias, String[] nombres) {
        int n = distancias.length;
        
        // Encabezado
        System.out.print("\n      ");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-8s", nombres != null ? nombres[i] : "V" + i);
        }
        System.out.println();
        System.out.println("    " + "-".repeat(8 * n));
        
        // Filas
        for (int i = 0; i < n; i++) {
            System.out.printf("%-6s", nombres != null ? nombres[i] : "V" + i);
            for (int j = 0; j < n; j++) {
                if (distancias[i][j] == INF) {
                    System.out.printf("%-8s", "∞");
                } else {
                    System.out.printf("%-8d", distancias[i][j]);
                }
            }
            System.out.println();
        }
    }
    
    /**
     * Imprime un camino de forma legible
     */
    public static void imprimirCamino(int[] camino, String[] nombres) {
        if (camino == null || camino.length == 0) {
            System.out.println("No hay camino");
            return;
        }
        
        for (int i = 0; i < camino.length; i++) {
            if (i > 0) System.out.print(" → ");
            System.out.print(nombres != null ? nombres[camino[i]] : "V" + camino[i]);
        }
        System.out.println();
    }
    
    /**
     * Crea un grafo de ejemplo y ejecuta el algoritmo
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("ALGORITMO DE FLOYD-WARSHALL");
        System.out.println("Caminos Mínimos entre Todos los Pares - O(V³)");
        System.out.println("=".repeat(70));
        
        // Ejemplo 1: Grafo pequeño con pesos positivos
        System.out.println("\n--- Ejemplo 1: Red de ciudades ---");
        
        String[] ciudades = {"A", "B", "C", "D"};
        int n1 = 4;
        int[][] grafo1 = {
            {0,   3,   INF, 7},
            {8,   0,   2,   INF},
            {5,   INF, 0,   1},
            {2,   INF, INF, 0}
        };
        
        System.out.println("\nGrafo original (matriz de adyacencia):");
        imprimirMatrizDistancias(grafo1, ciudades);
        
        Resultado resultado1 = ejecutar(grafo1);
        
        if (resultado1.tieneCicloNegativo) {
            System.out.println("\n⚠ El grafo contiene un ciclo negativo!");
        } else {
            System.out.println("\nMatriz de distancias mínimas:");
            imprimirMatrizDistancias(resultado1.distancias, ciudades);
            
            // Mostrar algunos caminos
            System.out.println("\nAlgunos caminos más cortos:");
            for (int i = 0; i < n1; i++) {
                for (int j = 0; j < n1; j++) {
                    if (i != j && resultado1.distancias[i][j] != INF) {
                        int[] camino = reconstruirCamino(resultado1.siguiente, i, j);
                        System.out.printf("  %s → %s (distancia %d): ", 
                            ciudades[i], ciudades[j], resultado1.distancias[i][j]);
                        imprimirCamino(camino, ciudades);
                    }
                }
            }
        }
        
        // Ejemplo 2: Grafo con pesos negativos
        System.out.println("\n" + "=".repeat(70));
        System.out.println("\n--- Ejemplo 2: Grafo con pesos negativos ---");
        
        String[] vertices2 = {"S", "T", "U", "V"};
        int n2 = 4;
        int[][] grafo2 = {
            {0,   1,   INF, INF},
            {INF, 0,   2,   INF},
            {INF, -4,  0,   3},
            {2,   INF, INF, 0}
        };
        
        System.out.println("\nGrafo original:");
        imprimirMatrizDistancias(grafo2, vertices2);
        
        Resultado resultado2 = ejecutar(grafo2);
        
        if (resultado2.tieneCicloNegativo) {
            System.out.println("\n⚠ El grafo contiene un ciclo negativo!");
        } else {
            System.out.println("\nMatriz de distancias mínimas:");
            imprimirMatrizDistancias(resultado2.distancias, vertices2);
        }
        
        // Ejemplo 3: Grafo completamente conectado
        System.out.println("\n" + "=".repeat(70));
        System.out.println("\n--- Ejemplo 3: Red de distribución ---");
        
        String[] nodos3 = {"Hub", "A", "B", "C", "D"};
        int n3 = 5;
        int[][] grafo3 = {
            {0,  4,  2,  7,  5},
            {4,  0,  1,  4,  3},
            {2,  1,  0,  3,  6},
            {7,  4,  3,  0,  2},
            {5,  3,  6,  2,  0}
        };
        
        System.out.println("\nGrafo original (grafo no dirigido):");
        imprimirMatrizDistancias(grafo3, nodos3);
        
        Resultado resultado3 = ejecutar(grafo3);
        
        System.out.println("\nMatriz de distancias mínimas:");
        imprimirMatrizDistancias(resultado3.distancias, nodos3);
        
        // Encontrar el centro del grafo (nodo con menor excentricidad)
        System.out.println("\nAnálisis de centralidad:");
        int mejorCentro = 0;
        int menorDistanciaMax = INF;
        
        for (int i = 0; i < n3; i++) {
            int distanciaMax = 0;
            int sumaDistancias = 0;
            
            for (int j = 0; j < n3; j++) {
                if (i != j && resultado3.distancias[i][j] != INF) {
                    distanciaMax = Math.max(distanciaMax, resultado3.distancias[i][j]);
                    sumaDistancias += resultado3.distancias[i][j];
                }
            }
            
            System.out.printf("  %s: Excentricidad=%d, Suma distancias=%d\n", 
                nodos3[i], distanciaMax, sumaDistancias);
            
            if (distanciaMax < menorDistanciaMax) {
                menorDistanciaMax = distanciaMax;
                mejorCentro = i;
            }
        }
        
        System.out.printf("\n✓ Nodo central: %s (excentricidad mínima: %d)\n", 
            nodos3[mejorCentro], menorDistanciaMax);
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("\n✓ Floyd-Warshall es ideal para:");
        System.out.println("  • Grafos densos");
        System.out.println("  • Cuando se necesitan TODOS los caminos más cortos");
        System.out.println("  • Grafos con pesos negativos (sin ciclos negativos)");
        System.out.println("  • Problemas de clausura transitiva");
    }
    
    /**
     * Obtiene el valor de INF para usar en los grafos
     */
    public static int getINF() {
        return INF;
    }
}

