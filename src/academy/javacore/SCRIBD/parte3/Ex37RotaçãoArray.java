package academy.javacore.SCRIBD.parte3;

import java.util.Arrays;

public class Ex37RotaçãoArray {
    static void main(String[] args) {
        // Rotacione elementos de um array para esquerda por k possições

        int[] arrayOriginal = {10, 20, 30, 40, 50};
        int temp = 0;
        int rotacao = 3;

        for (int j = 0; j < rotacao; j++) {
            temp = arrayOriginal[0];
            for (int i = 0; i < arrayOriginal.length - 1; i++) {
                arrayOriginal[i] = arrayOriginal[i + 1];
            }
            arrayOriginal[arrayOriginal.length - 1] = temp;
        }
        System.out.println(Arrays.toString(arrayOriginal));
    }
}
