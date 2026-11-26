# Analisis de Algoritmos de Ordenamiento

Este proyecto implementa y analiza seis algoritmos de ordenamiento utilizando Java. El objetivo es comparar sus tiempos de ejecución mediante arreglos de números aleatorios de diferentes tamaños.

## Algoritmos de Ordenamiento

Se implementaron los siguientes algoritmos:

- Insertion Sort (Ordenamiento por Inserción)
- Selection Sort (Ordenamiento por Selección)
- Bubble Sort (Ordenamiento de Burbuja)
- Merge Sort (Ordenamiento por Mezcla)
- Heap Sort (Ordenamiento por Montículo)
- Quick Sort (Ordenamiento Rápido)

## Objetivo

Analizar y comparar el rendimiento de diferentes algoritmos de ordenamiento mediante pruebas experimentales, observando cómo varían sus tiempos de ejecución a medida que aumenta la cantidad de elementos del arreglo o se cambian los numeros en el arreglo siendo la misma cantidad de elementos.

## Tecnologias Utilizadas

- Java
- Apache NetBeans
- GitHub

## Por que Java?
Escogi este lenguaje ya que es facil implementar los algoritmos. Por otra parte tengo mayor conocimiento de este lenguaje, asegurandome que estoy implementando bien el codigo. Tambien es facil implementar el .Random para crear datos aleatorios para el arreglo y me da la posibilidad de modificar cantidad de elementos en el.

## Estructura del Proyecto

```text
SortingProject/
├──ExceldeResultados.xlsx
├──Codigo/
   │
   ├── Main.java
   ├── InsertionSort.java
   ├── SelectionSort.java
   ├── BubbleSort.java
   ├── MergeSort.java
   ├── HeapSort.java
   └── QuickSort.java
```

## Funcionamiento

El programa solicita al usuario ingresar la cantidad de elementos que tendrá el arreglo.

Posteriormente, genera un arreglo con números aleatorios.

Cada algoritmo recibe una copia idéntica del arreglo original para garantizar que todos trabajen con los mismos datos.

Se mide el tiempo de ejecución de cada algoritmo utilizando el método `System.nanoTime()` de Java.

Los resultados se muestran en la consola en milisegundos.

## Ejecución del Proyecto

1. Abrir el proyecto en Apache NetBeans.
2. Ejecutar el archivo `Main.java`.
3. Ingresar la cantidad de elementos que tendrá el arreglo.
4. Esperar a que finalicen los seis algoritmos de ordenamiento.
5. Consultar los tiempos de ejecución mostrados en la consola.

## Resultados Experimentales

Los tiempos de ejecución obtenidos se registran en una hoja de cálculo de Excel para comparar el rendimiento de los seis algoritmos utilizando diferentes tamaños de arreglos.

