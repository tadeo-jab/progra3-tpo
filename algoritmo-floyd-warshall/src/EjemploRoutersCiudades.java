import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EjemploRoutersCiudades {

    private static void imprimirTabla(Grafo grafo) {
        List<Integer> vertices = new ArrayList<>(grafo.vertices());
        Collections.sort(vertices);

        System.out.print("    ");
        for (int destino : vertices) {
            System.out.printf("%6d", destino);
        }
        System.out.println();

        for (int origen : vertices) {
            System.out.printf("%4d", origen);
            for (int destino : vertices) {
                if (grafo.existeArista(origen, destino)) {
                    System.out.printf("%6d", grafo.pesoArista(origen, destino));
                } else if (origen == destino) {
                    System.out.printf("%6d", 0);
                } else {
                    System.out.printf("%6s", "-");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Grafo grafo = new GrafoMA();
        grafo.inicializarGrafo();

        grafo.agregarVertice(1);
        grafo.agregarVertice(2);
        grafo.agregarVertice(3);
        grafo.agregarVertice(4);

        grafo.agregarArista(1, 2, 10);
        grafo.agregarArista(1, 3, 5);
        grafo.agregarArista(2, 4, 20);
        grafo.agregarArista(3, 1, 15);
        grafo.agregarArista(4, 3, 30);

        Grafo resultado = FloydWarshall.alg(grafo);
        imprimirTabla(resultado);
    }
}

