package academy.javacore.SCRIBD.parte3;

import java.util.Arrays;

public class Ex35QuickSort {

    static void quickSort(int[] array, int inicio, int fim) {

        if (inicio >= fim) {
            return;
        }

        int pivo = array[fim];
        int menores = inicio;

        for (int i = inicio; i < fim; i++) {

            if (array[i] < pivo) {
                int temp = array[i];
                array[i] = array[menores];
                array[menores] = temp;
                menores++;
            }
        }

        int temp = array[menores];
        array[menores] = array[fim];
        array[fim] = temp;

        quickSort(array, inicio, menores - 1);
        quickSort(array, menores + 1, fim);
    }

    public static void main(String[] args) {

        int[] arrayInteiros = {8, 3, 1, 2, 0, 10, 2, 7};

        quickSort(arrayInteiros, 0, arrayInteiros.length - 1);
        System.out.println(Arrays.toString(arrayInteiros));
    }
}