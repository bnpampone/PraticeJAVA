package academy.javacore.SCRIBD.parte2;

public class Ex26MediaElementosEmArray {
    static void main(String[] args) {
        // Calcule a media de todos os valores em um array de numeros

        int[] arrayValues = {9,10,10,5,6,6,4,8,2,10};
        int soma = 0;
        for(int value : arrayValues){
            soma += value;
        }
        System.out.println(soma/arrayValues.length);
    }
}
