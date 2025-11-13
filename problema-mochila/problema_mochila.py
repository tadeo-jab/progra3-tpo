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
