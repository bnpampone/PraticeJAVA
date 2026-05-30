package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex015calculoFatorial {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Calcule a fatorial de um numero inteiro nao negativo
        System.out.println("Digite o numero para calcular a fatorial: ");
        int factorialNumber = sc.nextInt();
        int factorialResult = 1;
        if(factorialNumber < 0){
            return;
        } else {
            for (int i = factorialNumber; i >= 1; i--) {
                factorialResult *= i;
            }
            System.out.println(factorialNumber+"! = " + factorialResult);

        }
    }
}
