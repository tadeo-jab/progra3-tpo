"""
Algoritmo de Puntos Más Cercanos (Closest Pair of Points)
Implementación usando Divide y Conquista
Complejidad: O(n log n)
"""

import math
from typing import List, Tuple


class Punto:
    """Clase que representa un punto en el plano 2D"""
    
    def __init__(self, x: float, y: float):
        self.x = x
        self.y = y
    
    def __repr__(self):
        return f"({self.x}, {self.y})"


class PuntosMasCercanos:
    """Implementación del algoritmo de puntos más cercanos"""
    
    @staticmethod
    def distancia(p1: Punto, p2: Punto) -> float:
        """Calcula la distancia euclidiana entre dos puntos"""
        return math.sqrt((p1.x - p2.x)**2 + (p1.y - p2.y)**2)
    
    @staticmethod
    def fuerza_bruta(puntos: List[Punto]) -> Tuple[float, Punto, Punto]:
        """
        Encuentra el par de puntos más cercanos usando fuerza bruta
        Útil para conjuntos pequeños de puntos
        """
        n = len(puntos)
        min_dist = float('inf')
        punto1, punto2 = None, None
        
        for i in range(n):
            for j in range(i + 1, n):
                dist = PuntosMasCercanos.distancia(puntos[i], puntos[j])
                if dist < min_dist:
                    min_dist = dist
                    punto1, punto2 = puntos[i], puntos[j]
        
        return min_dist, punto1, punto2
    
    @staticmethod
    def franja_mas_cercana(franja: List[Punto], d: float) -> Tuple[float, Punto, Punto]:
        """
        Encuentra el par más cercano en la franja vertical
        """
        min_dist = d
        punto1, punto2 = None, None
        
        # Ordenar por coordenada y
        franja.sort(key=lambda p: p.y)
        
        # Para cada punto, solo necesitamos verificar los siguientes 7 puntos
        for i in range(len(franja)):
            j = i + 1
            while j < len(franja) and (franja[j].y - franja[i].y) < min_dist:
                dist = PuntosMasCercanos.distancia(franja[i], franja[j])
                if dist < min_dist:
                    min_dist = dist
                    punto1, punto2 = franja[i], franja[j]
                j += 1
        
        return min_dist, punto1, punto2
    
    @staticmethod
    def puntos_mas_cercanos_rec(px: List[Punto], py: List[Punto]) -> Tuple[float, Punto, Punto]:
        """
        Función recursiva que implementa divide y conquista
        px: puntos ordenados por x
        py: puntos ordenados por y
        """
        n = len(px)
        
        # Caso base: usar fuerza bruta para conjuntos pequeños
        if n <= 3:
            return PuntosMasCercanos.fuerza_bruta(px)
        
        # Dividir el conjunto en dos mitades
        mid = n // 2
        punto_medio = px[mid]
        
        # Dividir py también en dos mitades
        pyl = [p for p in py if p.x <= punto_medio.x]
        pyr = [p for p in py if p.x > punto_medio.x]
        
        # Resolver recursivamente
        dl, p1l, p2l = PuntosMasCercanos.puntos_mas_cercanos_rec(px[:mid], pyl)
        dr, p1r, p2r = PuntosMasCercanos.puntos_mas_cercanos_rec(px[mid:], pyr)
        
        # Encontrar la distancia mínima entre las dos mitades
        if dl < dr:
            d = dl
            punto1, punto2 = p1l, p2l
        else:
            d = dr
            punto1, punto2 = p1r, p2r
        
        # Construir la franja de puntos cercanos a la línea divisoria
        franja = [p for p in py if abs(p.x - punto_medio.x) < d]
        
        # Encontrar el par más cercano en la franja
        df, p1f, p2f = PuntosMasCercanos.franja_mas_cercana(franja, d)
        
        if df < d:
            return df, p1f, p2f
        else:
            return d, punto1, punto2
    
    @staticmethod
    def encontrar_mas_cercanos(puntos: List[Punto]) -> Tuple[float, Punto, Punto]:
        """
        Función principal que encuentra el par de puntos más cercanos
        """
        if len(puntos) < 2:
            raise ValueError("Se necesitan al menos 2 puntos")
        
        # Ordenar puntos por x y por y
        px = sorted(puntos, key=lambda p: p.x)
        py = sorted(puntos, key=lambda p: p.y)
        
        return PuntosMasCercanos.puntos_mas_cercanos_rec(px, py)


def main():
    """Función principal con ejemplos de uso"""
    
    print("=" * 60)
    print("ALGORITMO DE PUNTOS MÁS CERCANOS")
    print("Divide y Conquista - O(n log n)")
    print("=" * 60)
    
    # Ejemplo 1: Conjunto pequeño de puntos
    print("\n--- Ejemplo 1: Conjunto pequeño ---")
    puntos1 = [
        Punto(2, 3),
        Punto(12, 30),
        Punto(40, 50),
        Punto(5, 1),
        Punto(12, 10),
        Punto(3, 4)
    ]
    
    print(f"Puntos: {puntos1}")
    distancia, p1, p2 = PuntosMasCercanos.encontrar_mas_cercanos(puntos1)
    print(f"Par más cercano: {p1} y {p2}")
    print(f"Distancia: {distancia:.4f}")
    
    # Ejemplo 2: Conjunto más grande
    print("\n--- Ejemplo 2: Conjunto aleatorio ---")
    import random
    random.seed(42)
    
    puntos2 = [Punto(random.uniform(0, 100), random.uniform(0, 100)) for _ in range(20)]
    
    print(f"Generados {len(puntos2)} puntos aleatorios")
    distancia, p1, p2 = PuntosMasCercanos.encontrar_mas_cercanos(puntos2)
    print(f"Par más cercano: {p1} y {p2}")
    print(f"Distancia: {distancia:.4f}")
    
    # Ejemplo 3: Puntos en una línea
    print("\n--- Ejemplo 3: Puntos en línea horizontal ---")
    puntos3 = [
        Punto(1, 5),
        Punto(4, 5),
        Punto(7, 5),
        Punto(10, 5),
        Punto(15, 5)
    ]
    
    print(f"Puntos: {puntos3}")
    distancia, p1, p2 = PuntosMasCercanos.encontrar_mas_cercanos(puntos3)
    print(f"Par más cercano: {p1} y {p2}")
    print(f"Distancia: {distancia:.4f}")
    
    print("\n" + "=" * 60)


if __name__ == "__main__":
    main()

