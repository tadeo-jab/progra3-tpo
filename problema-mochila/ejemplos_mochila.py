from problema_mochila import Objeto, problema_mochila


def imprimir_ejemplo(numero, botin, capacidad):
    seleccion = problema_mochila(botin, capacidad)
    nombres = ", ".join(obj.nombre for obj in seleccion)
    valor = sum(obj.valor for obj in seleccion)
    peso = sum(obj.peso for obj in seleccion)
    print(f"Ejemplo {numero}: {nombres} -> valor {valor}, peso {peso}/{capacidad}")
    print()


def main():
    ejemplos = [
        (
            [
                Objeto(6, 30, "Bolsa de joyas"),
                Objeto(3, 14, "Reloj de oro"),
                Objeto(4, 16, "Obra de arte"),
            ],
            10,
        ),
        (
            [
                Objeto(10, 60, "Oro"),
                Objeto(20, 100, "Plata"),
                Objeto(30, 120, "Bronce"),
            ],
            50,
        ),
        (
            [
                Objeto(2, 40, "Mapa"),
                Objeto(3, 50, "Brujula"),
                Objeto(4, 65, "Raciones"),
                Objeto(5, 85, "Botiquin"),
            ],
            6,
        ),
        (
            [
                Objeto(4, 10, "Libro"),
                Objeto(2, 4, "Linterna"),
                Objeto(3, 5, "Ropa"),
                Objeto(1, 2, "Agua"),
            ],
            5,
        ),
        (
            [
                Objeto(5, 30, "Cámara"),
                Objeto(4, 28, "Chaqueta"),
                Objeto(6, 40, "Laptop"),
                Objeto(3, 20, "Cuaderno"),
            ],
            7,
        ),
        (
            [
                Objeto(3, 30, "Veneno"),
                Objeto(4, 35, "Espada"),
                Objeto(5, 45, "Escudo"),
                Objeto(2, 15, "Poción"),
            ],
            8,
        ),
    ]

    for idx, (botin, capacidad) in enumerate(ejemplos, start=1):
        imprimir_ejemplo(idx, botin, capacidad)


if __name__ == "__main__":
    main()

