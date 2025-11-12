# Trabajo Práctico Obligatorio - Algoritmos Avanzados

Colección de implementaciones de algoritmos clásicos en Python y Java para el curso de Programación III.

## 📂 Proyectos

### 1. Puntos Más Cercanos (Python)
**Carpeta**: `puntos-mas-cercanos/`  
**Técnica**: Divide y Conquista  
**Complejidad**: O(n log n)

Encuentra el par de puntos con menor distancia euclidiana en un conjunto de puntos 2D.

```bash
cd puntos-mas-cercanos
python main.py
```

**Características**:
- Implementación eficiente usando divide y conquista
- Comparación con fuerza bruta
- Ejemplos con conjuntos aleatorios y casos especiales

---

### 2. Selección de Actividades (Java)
**Carpeta**: `seleccion-de-actividades/`  
**Técnica**: Algoritmo Greedy (Voraz)  
**Complejidad**: O(n log n)

Selecciona el máximo número de actividades no solapadas en el tiempo.

```bash
cd seleccion-de-actividades/src
javac *.java
java SeleccionActividades
```

**Características**:
- Estrategia greedy óptima
- Comparación con fuerza bruta
- Visualización temporal de actividades
- Múltiples ejemplos prácticos

---

### 3. Problema de la Mochila (Python)
**Carpeta**: `problema-mochila/`  
**Técnica**: Programación Dinámica  
**Complejidad**: O(n × W)

Maximiza el valor de objetos en una mochila con capacidad limitada.

```bash
cd problema-mochila
python main.py
```

**Características**:
- Mochila 0/1 (Programación Dinámica)
- Mochila fraccionaria (Algoritmo Greedy)
- Comparación recursivo vs DP
- Medición de tiempos de ejecución

---

### 4. Algoritmo de Floyd-Warshall (Java)
**Carpeta**: `algoritmo-floyd-warshall/`  
**Técnica**: Programación Dinámica  
**Complejidad**: O(V³)

Encuentra los caminos más cortos entre todos los pares de vértices en un grafo.

```bash
cd algoritmo-floyd-warshall/src
javac FloydWarshall.java
java FloydWarshall
```

**Características**:
- Maneja pesos positivos y negativos
- Detecta ciclos negativos
- Reconstruye caminos completos
- Análisis de centralidad en redes
- Múltiples ejemplos de aplicación

---

## 🎯 Técnicas Implementadas

| Proyecto | Lenguaje | Técnica | Complejidad |
|----------|----------|---------|-------------|
| Puntos Más Cercanos | Python | Divide y Conquista | O(n log n) |
| Selección de Actividades | Java | Algoritmo Greedy | O(n log n) |
| Problema de la Mochila | Python | Programación Dinámica | O(n × W) |
| Floyd-Warshall | Java | Programación Dinámica | O(V³) |

## 📋 Requisitos

### Python
- Python 3.7 o superior
- No requiere dependencias externas (usa solo biblioteca estándar)

### Java
- JDK 8 o superior
- Compilador javac

## 🚀 Ejecución Rápida

### Todos los proyectos Python:
```bash
# Puntos más cercanos
python puntos-mas-cercanos/main.py

# Problema de la mochila
python problema-mochila/main.py
```

### Todos los proyectos Java:
```bash
# Selección de actividades
cd seleccion-de-actividades/src && javac *.java && java SeleccionActividades && cd ../..

# Floyd-Warshall
cd algoritmo-floyd-warshall/src && javac FloydWarshall.java && java FloydWarshall && cd ../..
```

## 📚 Estructura de Cada Proyecto

Cada proyecto incluye:
- ✅ **Código fuente completo** con implementación del algoritmo
- ✅ **README.md** con documentación detallada
- ✅ **Ejemplos de uso** múltiples con diferentes casos
- ✅ **Comentarios explicativos** en el código
- ✅ **Análisis de complejidad** temporal y espacial
- ✅ **Aplicaciones prácticas** del algoritmo

## 🎓 Conceptos Cubiertos

### Divide y Conquista
- División del problema en subproblemas
- Resolución recursiva
- Combinación de soluciones
- **Ejemplo**: Puntos más cercanos

### Algoritmos Greedy (Voraces)
- Selección óptima local
- Construcción incremental de la solución
- Garantía de optimalidad
- **Ejemplo**: Selección de actividades

### Programación Dinámica
- Subestructura óptima
- Solapamiento de subproblemas
- Memoización y tabulación
- Reconstrucción de soluciones
- **Ejemplos**: Mochila, Floyd-Warshall

## 📖 Documentación

Cada proyecto tiene su propio README.md con:
- Descripción del problema
- Explicación del algoritmo
- Análisis de complejidad
- Ejemplos de uso
- Aplicaciones prácticas
- Instrucciones de ejecución

## 👨‍💻 Autor

Trabajo Práctico Obligatorio  
Programación III - 2025-B

---

**Nota**: Todos los algoritmos están implementados con fines educativos, incluyendo múltiples ejemplos y comparaciones con enfoques alternativos.

