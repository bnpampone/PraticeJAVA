package academy.javacore.SCRIBD.parte2;

public class Ex022SomaElementosEmArray {
    static void main(String[] args) {
        // Some todos os elementos de um array de inteiros
        int[] arrayInteiros = {10,20,30,40};
        int soma = 0;
        for(int i : arrayInteiros){
            soma += i;
        }
        System.out.println(soma);
    }
}
