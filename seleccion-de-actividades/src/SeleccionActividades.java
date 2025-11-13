public class SeleccionActividades {

    public static class Actividad {
        int inicio;
        int fin;
        String nombre;

        public Actividad(int inicio, int fin, String nombre) {
            this.inicio = inicio;
            this.fin = fin;
            this.nombre = nombre;
        }

    }

    public static void mergePorFin(Actividad[] actividades, int ini, int fin, int[] mapeado){
        Actividad[] reorden = new Actividad[fin-ini+1];
        int[] reordenMap = new int[fin-ini+1];  
        int medio = (ini+fin)/2;
        int i = ini;
        int j = medio+1;
        for(int k = 0; k < (fin-ini); k++){
            if (((j > fin) || (actividades[i].fin <= actividades[j].fin)) && i <= medio) {
                reorden[k] = actividades[i];
                reordenMap[k] = mapeado[i];  
                i++;
            }
            else{
                reorden[k] = actividades[j];
                reordenMap[k] = mapeado[j];  
                j++;
            }
        }

        for(int k = 0; k < (fin-ini); k++){
            actividades[ini + k] = reorden[k];
            mapeado[ini + k] = reordenMap[k];  
        }
    }

    public static void ordenarPorFinMapeado(Actividad[] actividades, int ini, int fin, int[] mapeado){
        if(ini < fin){
            int medio = (ini+fin)/2;
            ordenarPorFinMapeado(actividades, ini, medio, mapeado);
            ordenarPorFinMapeado(actividades, medio+1, fin, mapeado);
            mergePorFin(actividades, ini, fin, mapeado);
        }
    }

    public static boolean[] seleccionActividades(Actividad[] actOriginal){
        Actividad[] actOrdenadas = actOriginal.clone();
        int[] mapeado = new int[actOriginal.length];
        
        for(int i = 0; i < mapeado.length; i++){
            mapeado[i] = i;
        }
        ordenarPorFinMapeado(actOrdenadas, 0, actOrdenadas.length-1, mapeado);

        boolean[] solucion = new boolean[actOriginal.length];
        int tActual = 0;
        for(int i = 0; i < actOriginal.length; i++){
            if (actOrdenadas[i].inicio > tActual){
                solucion[mapeado[i]] = true;
                tActual = actOrdenadas[i].fin;
            }
        }
        return solucion;
    }
}
