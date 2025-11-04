public class Quick {

    // Contador de pasos
    private static int paso = 1;

    // Método principal del algoritmo QuickSort
    public void quickSort(int[] array, int izquierda, int derecha,boolean pasos) {
        if (izquierda < derecha) {
            // Encuentra el índice del pivote después de la partición
            int indicePivote = particion(array, izquierda, derecha);

            // Mostrar el arreglo después de cada partición
            if(pasos){
            System.out.print("Paso " + paso++ + ": ");
            mostrarArray(array);
            }
            // Ordena recursivamente los subarreglos
            quickSort(array, izquierda, indicePivote - 1,pasos);
            quickSort(array, indicePivote + 1, derecha,pasos);
        }
    }

    // Método que organiza los elementos alrededor del pivote
    private int particion(int[] array, int izquierda, int derecha) {
        int pivote = array[derecha]; // Elegimos el último elemento como pivote
        int i = izquierda - 1;        // Índice del elemento más pequeño

        for (int j = izquierda; j < derecha; j++) {
            if (array[j] <= pivote) {
                i++;
                // Intercambia array[i] y array[j]
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        // Intercambia array[i + 1] con el pivote (array[derecha])
        int temp = array[i + 1];
        array[i + 1] = array[derecha];
        array[derecha] = temp;

        return i + 1; // Retorna la posición final del pivote
    }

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
