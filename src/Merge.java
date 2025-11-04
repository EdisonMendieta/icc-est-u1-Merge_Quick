public class Merge {

    // Contador de pasos
    private static int paso = 1;

    public void mergeSort(int[] array, int izquierda, int derecha,boolean pasos) {
        if (izquierda < derecha) {
            int medio = (izquierda + derecha) / 2;

            // Divide el arreglo en dos mitades
            mergeSort(array, izquierda, medio,pasos);
            mergeSort(array, medio + 1, derecha,pasos);

            // Fusiona las dos mitades
            merge(array, izquierda, medio, derecha);

            // Muestra el arreglo después de cada fusión
            if (pasos){
            System.out.print("Paso " + paso++ + ": ");
            mostrarArray(array);
            }
        }
    }

    // Método que combina (merge) dos subarreglos ordenados
    private void merge(int[] array, int izquierda, int medio, int derecha) {
        int n1 = medio - izquierda + 1;
        int n2 = derecha - medio;

        int[] L = new int[n1];
        int[] R = new int[n2];

        // Copiar datos a arreglos temporales
        for (int i = 0; i < n1; i++)
            L[i] = array[izquierda + i];
        for (int j = 0; j < n2; j++)
            R[j] = array[medio + 1 + j];

        int i = 0, j = 0;
        int k = izquierda;

        // Combina los arreglos L y R
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                array[k] = L[i];
                i++;
            } else {
                array[k] = R[j];
                j++;
            }
            k++;
        }

        // Copia los elementos restantes de L[]
        while (i < n1) {
            array[k] = L[i];
            i++;
            k++;
        }

        // Copia los elementos restantes de R[]
        while (j < n2) {
            array[k] = R[j];
            j++;
            k++;
        }
    }

    // Método auxiliar para mostrar el arreglo
    public static void mostrarArray(int[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1)
                System.out.print(", ");
        }
        System.out.println("]");
    }
}


