public class ShellSort {
    public static void sort(Videojuego[] A) {
        int n = A.length;
        int intv = n / 2;// Secuencia original shellsort (n/2)


        while (intv > 0) {
            for (int i = intv; i < n; i++) {
                Videojuego aux = A[i];
                int j = i;
                // Mueve celdas en saltos del tamaño del intervalo
                while (j >= intv && A[j - intv].compararCon(aux) > 0) {
                    A[j] = A[j - intv];
                    j = j - intv;
                }
                A[j] = aux; // Asignar objeto en su posicion ordenada
            }
            intv = intv / 2; // Seguir con la secuencia original (n/2, n/4 ...)
        }
    }
}
