public class MergeSort {
    public static void sort(Videojuego[] arr) {
        if (arr.length < 2) return;
        int mid = arr.length / 2; // Encuentrar el centro

        Videojuego[] l = new Videojuego[mid];
        Videojuego[] r = new Videojuego[arr.length - mid];

        // Separar en sub-arreglos izquierdo y derecho
        System.arraycopy(arr, 0, l, 0, mid);
        System.arraycopy(arr, mid, r, 0, arr.length - mid);

        sort(l); // Ordenar bloque izquierdo
        sort(r); // Ordenar bloque derecho

        merge(arr, l, r, mid, arr.length - mid); // Juntar
    }

    private static void merge(Videojuego[] arr, Videojuego[] l, Videojuego[] r, int left, int right) {
        int i = 0, j = 0, k = 0;
        // Seleccionar los elementos mas chicos de cada lista
        while (i < left && j < right) {
            if (l[i].compararCon(r[j]) <= 0) arr[k++] = l[i++];
            else arr[k++] = r[j++];
        }
        // Agregar Sobrantes
        while (i < left) arr[k++] = l[i++];
        while (j < right) arr[k++] = r[j++];
    }
}