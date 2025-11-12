import numpy as np

class Objeto:
    def __init__(self, peso, valor, nombre):
        self.peso = peso
        self.valor = valor
        self.nombre = nombre

class ItemMatriz:
    def __init__(self, objetos, valorTotal):
        self.objetos = objetos
        self.valorTotal = valorTotal


def problema_mochila(botin, pesoMochila):
    matriz = np.empty((len(botin), pesoMochila + 1), dtype=object)
    for i in range(len(botin)):
        for j in range(pesoMochila + 1):
            if i == 0:
                if botin[i].peso > j:
                    matriz[i,j] = ItemMatriz(set(), 0)
                else:
                    matriz[i,j] = ItemMatriz({ botin[i] }, botin[i].valor)
            else:
                if botin[i].peso > j:
                    matriz[i,j] = matriz[i - 1, j]
                else:
                    previo = matriz[i - 1][j - botin[i].peso]
                    if (previo.valorTotal + botin[i].valor) > matriz[i - 1][j].valorTotal:
                        nuevoConjunto = previo.objetos | {botin[i]}
                        nuevoTotal = previo.valorTotal + botin[i].valor
                        matriz[i, j] = ItemMatriz(nuevoConjunto, nuevoTotal)
                    else:
                        matriz[i,j] = matriz[i - 1, j]
            
    return matriz[len(botin)-1][pesoMochila].objetos




# Test
if __name__ == "__main__":
    print("Problema de la Mochila - Programación Dinámica")
    print("=" * 50)
    
    # Crear objetos de prueba
    botin = [
        Objeto(10, 60, "Oro"),
        Objeto(20, 100, "Plata"),
        Objeto(30, 120, "Bronce")
    ]
    
    pesoMochila = 50
    
    print(f"\nObjetos disponibles:")
    for i, obj in enumerate(botin, 1):
        print(f"  {i}. {obj.nombre}: peso={obj.peso}, valor={obj.valor}")
    
    print(f"\nCapacidad de la mochila: {pesoMochila}")
    
    # Resolver
    resultado = problema_mochila(botin, pesoMochila)
    
    # Calcular totales
    valor_total = sum(obj.valor for obj in resultado)
    peso_total = sum(obj.peso for obj in resultado)
    
    print(f"\n{'=' * 50}")
    print(f"Solución óptima:")
    print(f"  Valor total: {valor_total}")
    print(f"  Peso total: {peso_total}/{pesoMochila}")
    print(f"\nObjetos seleccionados:")
    for obj in resultado:
        print(f"  - {obj.nombre} (peso={obj.peso}, valor={obj.valor})")
    
    # Verificar otras combinaciones
    print(f"\n{'=' * 50}")
    print("Verificación de otras combinaciones:")
    print(f"  Oro + Plata + Bronce = peso {10+20+30} (NO CABE, excede {pesoMochila})")
    print(f"  Oro + Plata = peso {10+20}, valor {60+100}")
    print(f"  Oro + Bronce = peso {10+30}, valor {60+120}")
    print(f"  Plata + Bronce = peso {20+30}, valor {100+120} ← ÓPTIMO")
    print("=" * 50)




