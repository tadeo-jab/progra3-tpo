# Algoritmo de Floyd-Warshall

## Descripción
Implementación del **Algoritmo de Floyd-Warshall** para encontrar los **caminos más cortos entre todos los pares de vértices** en un grafo. Utiliza **Programación Dinámica** y puede manejar pesos negativos (siempre que no haya ciclos negativos).

## Complejidad
- **Tiempo**: O(V³) donde V es el número de vértices
- **Espacio**: O(V²)

## Características
- ✓ Encuentra caminos mínimos entre **todos los pares** de vértices
- ✓ Maneja **pesos positivos y negativos**
- ✓ Detecta **ciclos negativos**
- ✓ Reconstruye los caminos completos
- ✓ Más eficiente que ejecutar Dijkstra V veces para grafos densos

## Algoritmo

### Idea Principal
Usar **Programación Dinámica** considerando vértices intermedios:

```
dist[i][j][k] = distancia mínima de i a j usando solo vértices {0, 1, ..., k-1} como intermedios
```

### Recurrencia
```
dist[i][j][k] = min(
    dist[i][j][k-1],                           // No usar k como intermedio
    dist[i][k][k-1] + dist[k][j][k-1]         // Usar k como intermedio
)
```

### Optimización de Espacio
Podemos usar solo 2D eliminando la dimensión k:
```
dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j])
```

### Pseudocódigo
```
Para cada vértice intermedio k:
    Para cada vértice origen i:
        Para cada vértice destino j:
            Si i → k → j es más corto que i → j:
                Actualizar dist[i][j]
                Actualizar siguiente[i][j]
```

## Uso

```java
// Crear grafo (matriz de adyacencia)
int INF = FloydWarshall.getINF();
int[][] grafo = {
    {0,   3,   INF, 7},
    {8,   0,   2,   INF},
    {5,   INF, 0,   1},
    {2,   INF, INF, 0}
};

// Ejecutar algoritmo
FloydWarshall.Resultado resultado = FloydWarshall.ejecutar(grafo);

// Verificar ciclos negativos
if (resultado.tieneCicloNegativo) {
    System.out.println("⚠ Ciclo negativo detectado!");
} else {
    // Obtener distancia entre dos vértices
    int distancia = resultado.distancias[0][3];
    
    // Reconstruir camino
    int[] camino = FloydWarshall.reconstruirCamino(
        resultado.siguiente, 0, 3
    );
}
```

## Compilar y Ejecutar

```bash
# Compilar
cd algoritmo-floyd-warshall/src
javac FloydWarshall.java

# Ejecutar
java FloydWarshall
```

## Comparación con Otros Algoritmos

| Algoritmo | Complejidad | Grafos | Pesos Negativos | Todos los Pares |
|-----------|-------------|--------|-----------------|-----------------|
| Dijkstra | O(V² + E) o O((V+E) log V) | Cualquiera | ❌ No | ❌ No (necesita V ejecuciones) |
| Bellman-Ford | O(VE) | Cualquiera | ✓ Sí | ❌ No (necesita V ejecuciones) |
| Floyd-Warshall | O(V³) | Cualquiera | ✓ Sí | ✓ Sí |
| A* | O(E) | Cualquiera | Depende | ❌ No |

## Cuándo Usar Floyd-Warshall

### ✓ Ideal Para:
- Grafos **densos** (muchas aristas)
- Cuando se necesitan **todos** los caminos más cortos
- Grafos con **pesos negativos**
- Problemas de **clausura transitiva**
- Encontrar el **diámetro** del grafo
- Análisis de **centralidad** en redes

### ❌ No Recomendado Para:
- Grafos **dispersos** (pocas aristas) → Usar Dijkstra o Bellman-Ford
- Solo se necesita un camino → Usar Dijkstra o A*
- Grafos muy **grandes** (> 1000 vértices) → O(V³) es muy costoso

## Aplicaciones
- **Routing en redes**: Encontrar rutas óptimas entre todos los nodos
- **Análisis de redes sociales**: Medir cercanía entre usuarios
- **Logística**: Optimización de rutas de distribución
- **Juegos**: Pathfinding en mapas pequeños
- **Transporte**: Planificación de rutas en ciudades
- **Clausura transitiva**: Encontrar alcanzabilidad en grafos

## Detección de Ciclos Negativos
Si `dist[i][i] < 0` para algún i, hay un ciclo negativo alcanzable desde i.

## Extensiones
- Variante para contar número de caminos más cortos
- Encontrar el camino minimax (maximizar el mínimo peso)
- Clausura transitiva (alcanzabilidad)
- All-pairs bottleneck paths

