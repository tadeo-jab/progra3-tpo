"""
Problema de la Mochila (Knapsack Problem)
Implementación usando Programación Dinámica
Complejidad: O(n * W) donde n es el número de objetos y W es la capacidad
"""

from typing import List, Tuple
from dataclasses import dataclass


@dataclass
class Objeto:
    """Clase que representa un objeto con peso y valor"""
    nombre: str
    peso: int
    valor: int
    
    def __repr__(self):
        return f"{self.nombre} (peso={self.peso}, valor={self.valor})"
    
    def relacion_valor_peso(self) -> float:
        """Retorna la relación valor/peso del objeto"""
        return self.valor / self.peso if self.peso > 0 else 0


class ProblemaMochila:
    """Implementación del problema de la mochila 0/1"""
    
    @staticmethod
    def mochila_01_recursivo(objetos: List[Objeto], capacidad: int) -> Tuple[int, List[Objeto]]:
        """
        Versión recursiva (ineficiente) - Solo para comparación
        Complejidad: O(2^n)
        """
        def resolver(indice: int, capacidad_restante: int) -> Tuple[int, List[int]]:
            # Caso base
            if indice >= len(objetos) or capacidad_restante <= 0:
                return 0, []
            
            obj = objetos[indice]
            
            # Si el objeto no cabe, no lo incluimos
            if obj.peso > capacidad_restante:
                return resolver(indice + 1, capacidad_restante)
            
            # Opción 1: No incluir el objeto
            valor_sin, indices_sin = resolver(indice + 1, capacidad_restante)
            
            # Opción 2: Incluir el objeto
            valor_con_resto, indices_con = resolver(indice + 1, capacidad_restante - obj.peso)
            valor_con = obj.valor + valor_con_resto
            
            # Seleccionar la mejor opción
            if valor_con > valor_sin:
                return valor_con, [indice] + indices_con
            else:
                return valor_sin, indices_sin
        
        valor_max, indices = resolver(0, capacidad)
        objetos_seleccionados = [objetos[i] for i in indices]
        return valor_max, objetos_seleccionados
    
    @staticmethod
    def mochila_01_dp(objetos: List[Objeto], capacidad: int) -> Tuple[int, List[Objeto]]:
        """
        Versión con Programación Dinámica (óptima)
        Complejidad: O(n * W)
        
        Tabla DP: dp[i][w] = máximo valor con los primeros i objetos y capacidad w
        """
        n = len(objetos)
        
        # Crear tabla de programación dinámica
        # dp[i][w] = valor máximo usando objetos 0..i-1 con capacidad w
        dp = [[0 for _ in range(capacidad + 1)] for _ in range(n + 1)]
        
        # Llenar la tabla
        for i in range(1, n + 1):
            obj = objetos[i - 1]
            for w in range(capacidad + 1):
                # Opción 1: No incluir el objeto i
                dp[i][w] = dp[i - 1][w]
                
                # Opción 2: Incluir el objeto i (si cabe)
                if obj.peso <= w:
                    valor_incluyendo = dp[i - 1][w - obj.peso] + obj.valor
                    dp[i][w] = max(dp[i][w], valor_incluyendo)
        
        # Reconstruir la solución (qué objetos fueron seleccionados)
        objetos_seleccionados = []
        w = capacidad
        for i in range(n, 0, -1):
            # Si el valor cambió, significa que incluimos este objeto
            if dp[i][w] != dp[i - 1][w]:
                objetos_seleccionados.append(objetos[i - 1])
                w -= objetos[i - 1].peso
        
        objetos_seleccionados.reverse()
        return dp[n][capacidad], objetos_seleccionados
    
    @staticmethod
    def mochila_01_dp_optimizado(objetos: List[Objeto], capacidad: int) -> Tuple[int, List[Objeto]]:
        """
        Versión optimizada en espacio usando solo un arreglo 1D
        Complejidad temporal: O(n * W)
        Complejidad espacial: O(W)
        
        Nota: Esta versión calcula el valor máximo pero no reconstruye la solución
        """
        dp = [0] * (capacidad + 1)
        
        for obj in objetos:
            # Recorrer de derecha a izquierda para evitar usar el mismo objeto dos veces
            for w in range(capacidad, obj.peso - 1, -1):
                dp[w] = max(dp[w], dp[w - obj.peso] + obj.valor)
        
        return dp[capacidad], []
    
    @staticmethod
    def mochila_fraccionaria(objetos: List[Objeto], capacidad: int) -> Tuple[float, List[Tuple[Objeto, float]]]:
        """
        Problema de la mochila fraccionaria (se pueden tomar fracciones)
        Se resuelve con un algoritmo Greedy
        Complejidad: O(n log n)
        """
        # Ordenar por relación valor/peso (de mayor a menor)
        objetos_ordenados = sorted(objetos, key=lambda x: x.relacion_valor_peso(), reverse=True)
        
        valor_total = 0.0
        peso_actual = 0
        objetos_tomados = []
        
        for obj in objetos_ordenados:
            if peso_actual + obj.peso <= capacidad:
                # Tomar el objeto completo
                objetos_tomados.append((obj, 1.0))
                peso_actual += obj.peso
                valor_total += obj.valor
            else:
                # Tomar fracción del objeto
                espacio_restante = capacidad - peso_actual
                fraccion = espacio_restante / obj.peso
                objetos_tomados.append((obj, fraccion))
                valor_total += obj.valor * fraccion
                break
        
        return valor_total, objetos_tomados
    
    @staticmethod
    def imprimir_resultado(objetos: List[Objeto], capacidad: int, 
                          valor_max: int, seleccionados: List[Objeto]):
        """Imprime el resultado de manera formateada"""
        print(f"\nCapacidad de la mochila: {capacidad}")
        print(f"\nObjetos disponibles ({len(objetos)}):")
        for i, obj in enumerate(objetos, 1):
            print(f"  {i}. {obj}")
        
        print(f"\nObjetos seleccionados ({len(seleccionados)}):")
        peso_total = 0
        for i, obj in enumerate(seleccionados, 1):
            print(f"  {i}. {obj}")
            peso_total += obj.peso
        
        print(f"\n{'=' * 50}")
        print(f"Valor total: {valor_max}")
        print(f"Peso total: {peso_total}/{capacidad}")
        print(f"Espacio restante: {capacidad - peso_total}")
        print(f"{'=' * 50}")


def main():
    """Función principal con ejemplos de uso"""
    
    print("=" * 70)
    print("PROBLEMA DE LA MOCHILA (KNAPSACK PROBLEM)")
    print("Programación Dinámica - O(n * W)")
    print("=" * 70)
    
    # Ejemplo 1: Caso clásico pequeño
    print("\n--- Ejemplo 1: Caso clásico ---")
    objetos1 = [
        Objeto("Laptop", 3, 2000),
        Objeto("Cámara", 1, 1000),
        Objeto("Libro", 1, 300),
        Objeto("Reloj", 2, 1500),
        Objeto("Tablet", 2, 1200)
    ]
    capacidad1 = 5
    
    valor1, seleccionados1 = ProblemaMochila.mochila_01_dp(objetos1, capacidad1)
    ProblemaMochila.imprimir_resultado(objetos1, capacidad1, valor1, seleccionados1)
    
    # Ejemplo 2: Comparación con enfoque recursivo
    print("\n\n--- Ejemplo 2: Comparación recursivo vs DP ---")
    objetos2 = [
        Objeto("A", 2, 3),
        Objeto("B", 3, 4),
        Objeto("C", 4, 5),
        Objeto("D", 5, 6)
    ]
    capacidad2 = 8
    
    print("\nSolución con Recursión:")
    import time
    inicio = time.time()
    valor_rec, sel_rec = ProblemaMochila.mochila_01_recursivo(objetos2, capacidad2)
    tiempo_rec = time.time() - inicio
    print(f"Valor máximo: {valor_rec}")
    print(f"Objetos: {[obj.nombre for obj in sel_rec]}")
    print(f"Tiempo: {tiempo_rec*1000:.4f} ms")
    
    print("\nSolución con Programación Dinámica:")
    inicio = time.time()
    valor_dp, sel_dp = ProblemaMochila.mochila_01_dp(objetos2, capacidad2)
    tiempo_dp = time.time() - inicio
    print(f"Valor máximo: {valor_dp}")
    print(f"Objetos: {[obj.nombre for obj in sel_dp]}")
    print(f"Tiempo: {tiempo_dp*1000:.4f} ms")
    print(f"Mejora: {tiempo_rec/tiempo_dp:.1f}x más rápido")
    
    # Ejemplo 3: Mochila fraccionaria vs 0/1
    print("\n\n--- Ejemplo 3: Mochila 0/1 vs Fraccionaria ---")
    objetos3 = [
        Objeto("Oro", 10, 60),
        Objeto("Plata", 20, 100),
        Objeto("Bronce", 30, 120)
    ]
    capacidad3 = 50
    
    valor_01, sel_01 = ProblemaMochila.mochila_01_dp(objetos3, capacidad3)
    print("\nMochila 0/1 (objetos completos):")
    print(f"Valor máximo: {valor_01}")
    for obj in sel_01:
        print(f"  - {obj.nombre}: 100%")
    
    valor_frac, sel_frac = ProblemaMochila.mochila_fraccionaria(objetos3, capacidad3)
    print("\nMochila Fraccionaria (se pueden dividir):")
    print(f"Valor máximo: {valor_frac}")
    for obj, fraccion in sel_frac:
        print(f"  - {obj.nombre}: {fraccion*100:.1f}%")
    
    # Ejemplo 4: Caso más grande
    print("\n\n--- Ejemplo 4: Problema más grande ---")
    objetos4 = [
        Objeto("Objeto 1", 5, 10),
        Objeto("Objeto 2", 4, 40),
        Objeto("Objeto 3", 6, 30),
        Objeto("Objeto 4", 3, 50),
        Objeto("Objeto 5", 7, 35),
        Objeto("Objeto 6", 2, 25),
        Objeto("Objeto 7", 8, 45),
        Objeto("Objeto 8", 4, 20),
        Objeto("Objeto 9", 5, 15),
        Objeto("Objeto 10", 3, 30)
    ]
    capacidad4 = 20
    
    valor4, seleccionados4 = ProblemaMochila.mochila_01_dp(objetos4, capacidad4)
    ProblemaMochila.imprimir_resultado(objetos4, capacidad4, valor4, seleccionados4)
    
    print("\n" + "=" * 70)


if __name__ == "__main__":
    main()

