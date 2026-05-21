import java.util.Arrays;

public class RadixSort {
    public static void sort(Videojuego[] arr, String columna) {
        int n = arr.length;
        int[] claves = new int[n];

        // Mapea la columna seleccionada a un arreglo entero
        for (int i = 0; i < n; i++) {
            if (columna.equals("Plays")) claves[i] = arr[i].getPlays();
            else if (columna.equals("Wishlist")) claves[i] = arr[i].getWishlist();
            else if (columna.equals("Playing")) claves[i] = arr[i].getPlaying();
            else if (columna.equals("Backlogs")) claves[i] = arr[i].getBacklogs();
            else if (columna.equals("ID")) claves[i] = arr[i].getId();
            else if (columna.equals("Rating")) claves[i] = (int) (arr[i].getRating() * 10);
        }

        int max = Arrays.stream(claves).max().orElse(0);
        Videojuego[] output = new Videojuego[n];

        // Conteo por cada digito decimal
        for (int exp = 1; max / exp > 0; exp *= 10) {
            int[] count = new int[10];
            for (int i = 0; i < n; i++) count[(claves[i] / exp) % 10]++;
            for (int i = 1; i < 10; i++) count[i] += count[i - 1];

            for (int i = n - 1; i >= 0; i--) {
                int digito = (claves[i] / exp) % 10;
                output[count[digito] - 1] = arr[i];
                count[digito]--;
            }
            System.arraycopy(output, 0, arr, 0, n); // Actualiza arreglo base

            for (int i = 0; i < n; i++) {
                if (columna.equals("Plays")) claves[i] = arr[i].getPlays();
                else if (columna.equals("Wishlist")) claves[i] = arr[i].getWishlist();
                else if (columna.equals("Playing")) claves[i] = arr[i].getPlaying();
                else if (columna.equals("Backlogs")) claves[i] = arr[i].getBacklogs();
                else if (columna.equals("ID")) claves[i] = arr[i].getId();
                else if (columna.equals("Rating")) claves[i] = (int) (arr[i].getRating() * 10);
            }
        }
    }
}