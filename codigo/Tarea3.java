/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea3;

/**
 *
 * @author maria
 */

import java.util.Random;
import java.util.Scanner;

public class Tarea3 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Cantidad de elementos: ");
        int cantidad = entrada.nextInt();

        int[] original = generarArreglo(cantidad);

        System.out.println("\n================================");
        System.out.println("Elementos: " + cantidad);
        System.out.println("================================");

        probarSort("Insertion Sort", original, 1);
        probarSort("Selection Sort", original, 2);
        probarSort("Bubble Sort", original, 3);
        probarSort("Merge Sort", original, 4);
        probarSort("Heap Sort", original, 5);
        probarSort("Quick Sort", original, 6);

        entrada.close();
    }

    public static int[] generarArreglo(int cantidad) {

        int[] arreglo = new int[cantidad];

        Random random = new Random();

        for (int i = 0; i < cantidad; i++) {
            arreglo[i] = random.nextInt(1000000);
        }

        return arreglo;
    }

    public static void probarSort(
        String nombre, int[] original, int opcion) {

        int[] copia = original.clone();

        long inicio = System.nanoTime();

        switch (opcion) {

            case 1:
                InsertionSort.ordenar(copia);
                break;

            case 2:
                SelectionSort.ordenar(copia);
                break;

            case 3:
                BubbleSort.ordenar(copia);
                break;

            case 4:
                MergeSort.ordenar(copia);
                break;

            case 5:
                HeapSort.ordenar(copia);
                break;

            case 6:
                QuickSort.ordenar(copia);
                break;
        }

        long fin = System.nanoTime();

        double tiempo = (fin - inicio) / 1000000.0;

        System.out.printf("%-18s %.4f ms%n", nombre, tiempo);
    }
}
