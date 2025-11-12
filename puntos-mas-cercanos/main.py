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


def puntos_mas_cercanos(P):
    px = sorted(P, key=lambda p: p.x)
    py = sorted(P, key=lambda p: p.y)
    return pmc_rec(px, py)

def distancia(p, q):
    return math.sqrt((q.y - p.y)**2 + (q.x - p.x)**2)


def pmc_rec(px, py):
    if len(px) == 2:
        return ParSolucion(px[0], px[1], distancia(px[0], px[1]))
    elif len(px) == 3:
        x = ParSolucion(px[0], px[1], distancia(px[0], px[1]))
        y = ParSolucion(px[1], px[2], distancia(px[1], px[2]))
        z = ParSolucion(px[2], px[0], distancia(px[2], px[0]))
        return min([x,y,z], key=lambda s: s.dist)
    else:
        medio = len(px) // 2
        px_a = px[:medio]
        px_b = px[medio:]
        py_a = [p for p in py if p in px_a]
        py_b = [q for q in py if q in px_b]

        a = pmc_rec(px_a, py_a)
        b = pmc_rec(px_b, py_b)
        c = min([a,b], key=lambda s: s.dist)

        d = puntos_intermedios(py, px[medio].x, c.dist)

        return min([c,d], key=lambda s: s.dist)


def puntos_intermedios(py, medio, dist):
    izq_lim = medio - dist
    der_lim = medio + dist
    franja = [p for p in py if (p.x >= izq_lim and p.x <= der_lim)]
    r = ParSolucion(None, None, math.inf)

    for i in range(len(franja)):
        limite = min(len(franja), i + 7)
        for k in range(1, limite - i):
            it_dist = distancia(franja[i], franja[i+k])
            if it_dist < r.dist:
                r = ParSolucion(franja[i], franja[i+k], it_dist)
    
    return r