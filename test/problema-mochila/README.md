# Problema de la Mochila (Knapsack Problem)

## Descripción
Implementación del clásico **Problema de la Mochila 0/1** usando **Programación Dinámica**. Dado un conjunto de objetos con peso y valor, y una mochila con capacidad limitada, el objetivo es maximizar el valor total de los objetos seleccionados sin exceder la capacidad.

## Variantes Implementadas

### 1. Mochila 0/1 (Principal)
- Cada objeto se toma completo o no se toma
- **Complejidad**: O(n × W) donde n = objetos, W = capacidad
- **Técnica**: Programación Dinámica

### 2. Mochila Fraccionaria
- Se pueden tomar fracciones de objetos
- **Complejidad**: O(n log n)
- **Técnica**: Algoritmo Greedy

## Algoritmo de Programación Dinámica

### Tabla DP
```
dp[i][w] = máximo valor usando objetos 0..i-1 con capacidad w
```

### Recurrencia
```
dp[i][w] = max(
    dp[i-1][w],                      // No incluir objeto i
    dp[i-1][w-peso[i]] + valor[i]    // Incluir objeto i
)
```

### Pasos
1. **Crear tabla**: dp de tamaño (n+1) × (W+1)
2. **Llenar tabla**: Para cada objeto y cada capacidad
   - Decidir si incluir o no incluir el objeto
   - Tomar el máximo valor
3. **Reconstruir solución**: Rastrear desde dp[n][W] hacia atrás

## Uso

```python
from main import Objeto, ProblemaMochila

# Crear objetos
objetos = [
    Objeto("Laptop", 3, 2000),
    Objeto("Cámara", 1, 1000),
    Objeto("Libro", 1, 300),
    Objeto("Reloj", 2, 1500),
]

# Resolver
capacidad = 5
valor_max, seleccionados = ProblemaMochila.mochila_01_dp(objetos, capacidad)

print(f"Valor máximo: {valor_max}")
print("Objetos seleccionados:")
for obj in seleccionados:
    print(f"  - {obj}")
```

## Ejecutar

```bash
python main.py
```

## Comparación de Enfoques

| Enfoque | Complejidad Temporal | Complejidad Espacial | Optimalidad |
|---------|---------------------|---------------------|-------------|
| Recursivo puro | O(2^n) | O(n) | Óptima |
| Programación Dinámica | O(n × W) | O(n × W) | Óptima |
| DP optimizado | O(n × W) | O(W) | Óptima |
| Greedy (fraccionaria) | O(n log n) | O(1) | Óptima (solo fraccionaria) |

## Aplicaciones
- Optimización de inversiones con presupuesto limitado
- Selección de proyectos con recursos limitados
- Carga de contenedores/camiones
- Asignación de memoria en sistemas
- Planificación de tareas con tiempo limitado
- Selección de productos en e-commerce con presupuesto

## Extensiones
- Mochila múltiple (varias mochilas)
- Mochila ilimitada (cantidad infinita de cada objeto)
- Mochila multidimensional (múltiples restricciones)
- Mochila con dependencias entre objetos

