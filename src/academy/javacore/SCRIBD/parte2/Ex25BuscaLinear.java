package academy.javacore.SCRIBD.parte2;

import java.util.Scanner;

public class Ex25BuscaLinear {
    static void main(String[] args) {
        // Procure por um valor em um array e retorne o seu indice, e caso nao encontrar, retorne -1
        Scanner scanner = new Scanner(System.in);
        int[] arrayOriginal = {5,7,12,15};
        int find = scanner.nextInt();
        boolean test = false;

        for (int i = 0; i < arrayOriginal.length; i++) {
            if(find == arrayOriginal[i]){
                test = true;
            }
        }
        if(test){
            System.out.println(find);
        }
        else {
            System.out.println("-1");
        }
    }
}
