public class SeleccionDirecta {
    public static void sort(Videojuego[] A) {
        int n = A.length;

        // Avanzar celda por celda buscando el menor
        for (int i = 0; i < n - 1; i++) {
            int menor = i;
            for (int j = i + 1; j < n; j++) {
                // Almacenar el indice del elemento mas chico
                if (A[j].compararCon(A[menor]) < 0) menor = j;
            }
            // Intercambiar el objeto de la posicion al menor
            Videojuego aux = A[i];
            A[i] = A[menor];
            A[menor] = aux;
        }
    }
}
