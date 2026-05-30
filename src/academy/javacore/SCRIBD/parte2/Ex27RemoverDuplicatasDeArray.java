package academy.javacore.SCRIBD.parte2;

public class Ex27RemoverDuplicatasDeArray {
    static void main(String[] args) {
        // Escreva um progama que crie um novo array contedo os elementos do array original sem duplicatas

        int[] arrayOriginal = {8,20,20,35,40,35,8,94};
        int[] arrayDuplicata = new int[8];
        int tamanho = 0;

        for (int j = 0; j < arrayOriginal.length; j++) {
            boolean existe = false;
            for (int i = 0; i <= tamanho; i++) {
                if (arrayOriginal[j] == arrayDuplicata[i]) {
                    existe = true;
                }
            }
            if(!existe) {
                arrayDuplicata[tamanho] = arrayOriginal[j];
                tamanho++;
            }
        }
        for (int i = 0; i < tamanho; i++) {
            System.out.print(arrayDuplicata[i] + " ");
        }
    }
}
