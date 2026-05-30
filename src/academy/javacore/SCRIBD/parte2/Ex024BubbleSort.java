package academy.javacore.SCRIBD.parte2;

public class Ex024BubbleSort {
    static void main(String[] args) {
        // Implemente o algoritimo bubble sort para ordenar um array de inteiros em ordem crescente
        int[] arrayInteiros = {30,20,13,96,22};
        int temp;

        for (int j = 0; j < arrayInteiros.length; j++) {
        for (int i = 0; i < arrayInteiros.length - 1; i++) {
            if (arrayInteiros[i] > arrayInteiros[i + 1]) {
                temp = arrayInteiros[i];
                arrayInteiros[i] = arrayInteiros[i + 1];
                arrayInteiros[i + 1] = temp;

              }
            }
        }
        for(int array : arrayInteiros){
            System.out.println(array);
        }
    }
}
