package academy.javacore.SCRIBD.parte3;

public class Ex36SegundoMaiorElemento {
    static void main(String[] args) {
        // Encontre o segundo maior elemento em um array sem ordena-lo completamente

        int[] arrayInteiros = {10,2,4,6,7,8,44,33};
        int temp = 0;
        int maior = arrayInteiros[0];
        int segundo = 0;

        for (int i = 0; i < arrayInteiros.length; i++) {
                if(arrayInteiros[i] > maior){
                    segundo = maior;
                    maior = arrayInteiros[i];
            } else if(arrayInteiros[i] > segundo){
                    segundo = arrayInteiros[i];
                }
        }
        System.out.println(segundo);
    }
}
