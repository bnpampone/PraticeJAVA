package academy.javacore.SCRIBD.parte2;

public class Ex023MaiorValorEmArray {
    static void main(String[] args) {
        // Encontre e Imprima o maior elemento em um Array de inteiros
        int[] arrayInteiros = {20,30,40,29};
        int maior = arrayInteiros[0];
        for (int i = 0; i < arrayInteiros.length; i++) {
            if(maior < arrayInteiros[i]){
                maior = arrayInteiros[i];
            }
        }
        System.out.println(maior);
    }
}
