from solucion_dyc import Punto, puntos_mas_cercanos
from solucion_ingenua import puntos_mas_cercanos_fb  # noqa: F401



def imprimir_ejemplo(numero, puntos):
    solucion = puntos_mas_cercanos(puntos)
    #solucion = puntos_mas_cercanos_fb(puntos)
    par_p = f"({solucion.p.x}, {solucion.p.y})"
    par_q = f"({solucion.q.x}, {solucion.q.y})"
    print(f"Ejemplo {numero}: {par_p} - {par_q} -> Distancia: {solucion.dist:.4f}")


def main():
    ejemplos = [
        [
            Punto(0, 0),
            Punto(2, 2),
            Punto(3, 3),
            Punto(1, 1),
        ],
        [
            Punto(-2, 4),
            Punto(-1, 4),
            Punto(5, -1),
            Punto(3, 2),
        ],
        [
            Punto(0, 5),
            Punto(5, 0),
            Punto(3, 4),
            Punto(4, 3),
            Punto(8, 8),
        ],
        [
            Punto(-3, -3),
            Punto(-2, -1),
            Punto(-2, -2),
            Punto(2, 2),
            Punto(4, 4),
        ],
        [
            Punto(10, 10),
            Punto(10.5, 10.5),
            Punto(12, 12),
            Punto(11, 11),
            Punto(9.8, 9.7),
        ],
    ]

    for idx, puntos in enumerate(ejemplos, start=1):
        imprimir_ejemplo(idx, puntos)


if __name__ == "__main__":
    main()

