package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex003maiorDeDoisNumeros {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        // Receba dois numeros inteiros e diga qual deles é maior
        System.out.println("Digite o NUMERO 1:");
        int num1 = scanner.nextInt();
        System.out.println("Digite o NUMERO 2:");
        int num2 = scanner.nextInt();

        if(num1 > num2){
            System.out.println("Numero 1 > Numero 2");
        } else {
            System.out.println("Numero 2 > Numero 1");
        }

    }
}
