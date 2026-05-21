public class QuickSort {
    public static void sort(Videojuego[] A) {
        recursivo(A, 0, A.length - 1);
    }

    private static void recursivo(Videojuego[] A, int ini, int fin) {
        int izq = ini, der = fin, pos = ini;
        boolean band = true;

        //Intercambiar extremos moviendo el indice del pivote
        while (band) {
            band = false;
            while (A[pos].compararCon(A[der]) <= 0 && pos != der) der--;
            if (pos != der) {
                intercambiar(A, pos, der);
                pos = der;
                while (A[pos].compararCon(A[izq]) >= 0 && pos != izq) izq++;
                if (pos != izq) {
                    band = true;
                    intercambiar(A, pos, izq);
                    pos = izq;
                }
            }
        }
        // Ejecucion recursiva de bloques laterales
        if ((pos - 1) > ini) recursivo(A, ini, pos - 1);
        if (fin > (pos + 1)) recursivo(A, pos + 1, fin);
    }

    private static void intercambiar(Videojuego[] A, int i, int j) {
        Videojuego aux = A[i];
        A[i] = A[j];
        A[j] = aux;
    }
}