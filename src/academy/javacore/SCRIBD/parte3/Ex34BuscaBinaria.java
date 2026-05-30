package academy.javacore.SCRIBD.parte3;

import java.util.Arrays;

public class Ex34BuscaBinaria {
    static void main(String[] args) {
        // Implemente um algoritimo de busca binaria, para encontrar um elemento em um array previamente ordenado


        int[] arrayOriginal = {5,2,6,14,11,10,1};
        int temp = 0;

        for (int j = 0; j < arrayOriginal.length; j++) {
            for (int i = 0; i < arrayOriginal.length - 1; i++) {
                if (arrayOriginal[i] > arrayOriginal[i + 1]) {
                    temp = arrayOriginal[i];
                    arrayOriginal[i] = arrayOriginal[i + 1];
                    arrayOriginal[i + 1] = temp;

                }
            }
        }

        System.out.println(Arrays.toString(arrayOriginal));

        int valor = 14;
        int min = 0;
        int max = arrayOriginal.length - 1;

        while (min<=max) {
            int middle = (min + max)/2;

            if (valor == arrayOriginal[middle]) {
                System.out.println(valor);
                break;
            } else if (valor > arrayOriginal[middle]) {
                min = middle + 1;
            } else if (valor < arrayOriginal[middle]) {
                max = middle - 1;
            }
        }
        }
    }
