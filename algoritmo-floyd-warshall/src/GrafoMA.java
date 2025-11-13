import java.util.HashSet;
import java.util.Set;

public class GrafoMA implements Grafo{
	
	final int max = 77;		
	int[][] mAdy;				
	int cantidadVertices;		
	int[] etiquetas;			
	
	private int vertice2indice(int vertice) {
		int i = 0;
		while(etiquetas[i] != vertice)
			i++;
		return i;
	}
	
	@Override
	public void inicializarGrafo() {
		mAdy = new int[max][max];
		etiquetas = new int[max];
		cantidadVertices = 0;
	}
	
	
	@Override
	public void agregarVertice(int x) {
		etiquetas[cantidadVertices] = x;
		for(int i = 0; i <= cantidadVertices; i++) {
			mAdy[i][cantidadVertices] = 0;
			mAdy[cantidadVertices][i] = 0;
		}
		
		cantidadVertices++;
	}
	
	
	@Override
	public void eliminarVertice(int x) {
		int inx = vertice2indice(x);
		
		etiquetas[inx] = etiquetas[cantidadVertices - 1];
		
		for(int j = 0; j < cantidadVertices; j++)
			mAdy[inx][j] = mAdy[cantidadVertices-1][j];
		
		for(int j = 0; j < cantidadVertices; j++)
			mAdy[j][inx] = mAdy[j][cantidadVertices-1];
		
		cantidadVertices--;
	}
	
	@Override
	public void agregarArista(int x, int y, int w) {
		int origen = vertice2indice(x);
		int destino = vertice2indice(y);
		mAdy[origen][destino] = w;
	}
	
	
	@Override
	public void eliminarArista(int x, int y) {
		int origen = vertice2indice(x);
		int destino = vertice2indice(y);
		mAdy[origen][destino] = 0;
	}
	
	
	@Override
	public int pesoArista(int x, int y) {
		int origen = vertice2indice(x);
		int destino = vertice2indice(y);
		return mAdy[origen][destino];
	}
	
	
	@Override
	public boolean existeArista(int x, int y) {
		int origen = vertice2indice(x);
		int destino = vertice2indice(y);
		return (mAdy[origen][destino] != 0);
	}
	
	@Override
	public Set<Integer> vertices() {
		Set<Integer> resultado = new HashSet<>();
		for(int i = 0; i < cantidadVertices; i++) {
			resultado.add(etiquetas[i]);
		}
		return resultado;
	}

	@Override
	public Grafo copiar() {
		GrafoMA copia = new GrafoMA();
		copia.inicializarGrafo();
		copia.cantidadVertices = this.cantidadVertices;
		System.arraycopy(this.etiquetas, 0, copia.etiquetas, 0, this.cantidadVertices);
		for(int i = 0; i < this.cantidadVertices; i++) {
			System.arraycopy(this.mAdy[i], 0, copia.mAdy[i], 0, this.cantidadVertices);
		}
		return copia;
	}
	
}
