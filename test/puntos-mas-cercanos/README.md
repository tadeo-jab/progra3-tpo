# Puntos Más Cercanos (Closest Pair of Points)

## Descripción
Implementación del algoritmo de **Puntos Más Cercanos** usando la técnica de **Divide y Conquista**. Este algoritmo encuentra el par de puntos con la menor distancia euclidiana en un conjunto de puntos en el plano 2D.

## Complejidad
- **Tiempo**: O(n log n)
- **Espacio**: O(n)

## Algoritmo

### Estrategia Divide y Conquista
1. **Dividir**: Ordenar los puntos por coordenada x y dividir el conjunto en dos mitades
2. **Conquistar**: Encontrar recursivamente los pares más cercanos en cada mitad
3. **Combinar**: Verificar si existe un par más cercano con puntos en ambas mitades

### Optimización de la Franja
Para puntos en la franja vertical (cerca de la línea divisoria), solo necesitamos verificar hasta 7 puntos siguientes para cada punto, gracias a propiedades geométricas.

## Uso

```python
from main import Punto, PuntosMasCercanos

# Crear puntos
puntos = [
    Punto(2, 3),
    Punto(12, 30),
    Punto(40, 50),
    Punto(5, 1),
    Punto(12, 10),
    Punto(3, 4)
]

# Encontrar el par más cercano
distancia, punto1, punto2 = PuntosMasCercanos.encontrar_mas_cercanos(puntos)

print(f"Par más cercano: {punto1} y {punto2}")
print(f"Distancia: {distancia:.4f}")
```

## Ejecutar

```bash
python main.py
```

## Aplicaciones
- Análisis de clusters
- Detección de colisiones en videojuegos
- Análisis de patrones geográficos
- Procesamiento de imágenes
- Minería de datos

