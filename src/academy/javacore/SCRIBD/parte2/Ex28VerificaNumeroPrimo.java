package academy.javacore.SCRIBD.parte2;

import java.util.Scanner;

public class Ex28VerificaNumeroPrimo {
    static void main(String[] args) {
        // Receba um numero inteiro e verifique se ele é primo
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();
        int incrementador = 0;
        for (int i = 1; i <= number; i++) {
            if(number % i == 0){
                incrementador++;
            }
            if(incrementador > 2){
                break;
            }
        }
        if(incrementador > 2){
            System.out.println("NÃO É PRIMO");
        }
        else {
            System.out.println("É PRIMO");
        }
    }
}
