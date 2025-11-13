
import java.util.Set;

public class FloydWarshall {
    public static Grafo alg(Grafo G){
        Grafo R = G.copiar();
        Set<Integer> vertices = G.vertices();
        for (int k : vertices){
            for(int i : vertices){
                for (int j : vertices){
                    if((i != j) && R.existeArista(i, k) && R.existeArista(k, j)){
                        int pesoI = R.pesoArista(i, k);
                        int pesoJ = R.pesoArista(k, j);
                        if(R.existeArista(i, j)){
                            if((pesoI + pesoJ) < R.pesoArista(i, j)){
                                R.agregarArista(i, j, pesoI + pesoJ);
                            }
                        }
                        else{
                            R.agregarArista(i, j, pesoI + pesoJ);
                        }
                    }
                }
            }
        }
        return R;
    }
}
