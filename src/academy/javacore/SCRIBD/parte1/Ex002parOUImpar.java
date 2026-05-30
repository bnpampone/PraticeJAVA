package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex002parOUImpar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Leia dois numeros e imprima o maior
        System.out.println("Digite um numero: ");
        int num1 = scanner.nextInt();
        if(num1 % 2 == 0){
            System.out.println("Par");
        }else{
            System.out.println("Impar");
        }

    }
}
