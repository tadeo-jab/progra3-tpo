import java.util.Set;

public interface Grafo {
	public void inicializarGrafo();
	public void agregarVertice(int a);
	public void eliminarVertice(int a);
	public void agregarArista(int a, int b, int w);
	public void eliminarArista(int a, int b);
	public int pesoArista(int a, int b);
	public boolean existeArista(int a, int b);
	public Set<Integer> vertices();
	public Grafo copiar();
}
