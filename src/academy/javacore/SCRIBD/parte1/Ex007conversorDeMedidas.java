package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex007conversorDeMedidas {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        // Faça um progama que converte um valor de METROS para CENTIMETROS

        System.out.println("Insira o valor em metros: ");
        int a = scanner.nextInt();
        int cm = a * 100;
        System.out.println("O valor de " + a + "m em cm é igual a " + cm + "cm");
    }
}
