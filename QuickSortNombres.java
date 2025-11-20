import java.io.*;
import java.util.*;

public class QuickSortNombres {

    // Método QuickSort
    public static void quickSort(String[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // Partición del QuickSort
    public static int partition(String[] arr, int low, int high) {
        String pivot = arr[high];
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            // Comparación alfabética
            if (arr[j].compareToIgnoreCase(pivot) < 0) {
                i++;

                String temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Intercambio final
        String temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Mostrar archivo de entrada
            System.out.print("Ingresa el nombre del archivo de entrada: ");
            String archivoEntrada = sc.nextLine();

            File file = new File(archivoEntrada);
            Scanner lector = new Scanner(file);

            ArrayList<String> lista = new ArrayList<>();

            System.out.println("\n--- CONTENIDO DEL ARCHIVO ---");
            while (lector.hasNextLine()) {
                String nombre = lector.nextLine();
                System.out.println(nombre);
                lista.add(nombre);
            }
            lector.close();

            // Convertir a arreglo para ordenar
            String[] nombres = lista.toArray(new String[0]);

            // Ordenar con QuickSort
            quickSort(nombres, 0, nombres.length - 1);

            // Pedir archivo de salida
            System.out.print("\nIngresa nombre del archivo de salida: ");
            String archivoSalida = sc.nextLine();

            PrintWriter writer = new PrintWriter(archivoSalida);

            System.out.println("\n--- NOMBRES ORDENADOS ---");
            for (String n : nombres) {
                System.out.println(n);
                writer.println(n);
            }

            writer.close();
            System.out.println("\n✓ Archivo guardado correctamente.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
