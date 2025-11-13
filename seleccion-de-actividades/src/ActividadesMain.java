public class ActividadesMain {

    public static void main(String[] args) {
        SeleccionActividades.Actividad[] ejemplo1 = {
            new SeleccionActividades.Actividad(1, 4, "A"),
            new SeleccionActividades.Actividad(3, 5, "B"),
            new SeleccionActividades.Actividad(0, 6, "C"),
            new SeleccionActividades.Actividad(5, 7, "D"),
            new SeleccionActividades.Actividad(8, 9, "E"),
            new SeleccionActividades.Actividad(5, 9, "F")
        };

        SeleccionActividades.Actividad[] ejemplo2 = {
            new SeleccionActividades.Actividad(2, 3, "G"),
            new SeleccionActividades.Actividad(1, 5, "H"),
            new SeleccionActividades.Actividad(4, 6, "I"),
            new SeleccionActividades.Actividad(6, 7, "J"),
            new SeleccionActividades.Actividad(7, 9, "K")
        };

        imprimirEjemplo(1, ejemplo1);
        imprimirEjemplo(2, ejemplo2);
    }

    private static void imprimirEjemplo(int numero, SeleccionActividades.Actividad[] actividades) {
        boolean[] seleccionadas = SeleccionActividades.seleccionActividades(actividades);
        System.out.println("Ejemplo " + numero + " (seleccionadas): " + listarSeleccionadas(actividades, seleccionadas));
        System.out.println();
    }

    private static String listarSeleccionadas(SeleccionActividades.Actividad[] actividades, boolean[] seleccionadas) {
        StringBuilder sb = new StringBuilder();
        boolean primero = true;
        for (int i = 0; i < actividades.length; i++) {
            if (seleccionadas[i]) {
                if (!primero) {
                    sb.append(", ");
                }
                sb.append(actividades[i].nombre);
                primero = false;
            }
        }
        return sb.toString();
    }
}

