import math

class Punto:
    def __init__(self, x, y):
        self.x = x
        self.y = y

class ParSolucion:
    def __init__(self, p, q, dist):
        self.p = p
        self.q = q
        self.dist = dist

def distancia(p, q):
    return math.sqrt((q.y - p.y)**2 + (q.x - p.x)**2)

def puntos_mas_cercanos_fb(puntos):
    par_actual = ParSolucion(None, None, math.inf)

    for p in puntos:
        for q in puntos:
            if p != q:
                it_dist = distancia(p, q)
                if it_dist < par_actual.dist:
                    par_actual = ParSolucion(p, q, it_dist)
    
    return par_actual

