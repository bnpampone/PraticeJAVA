package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex006areaRetangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Faça um progama que mostre a area de um retangulo, lendo valor da base e altura
        System.out.println("Digite o numero da base e da altura a seguir, respectivamente: ");
        int b = scanner.nextInt();
        int h = scanner.nextInt();
        int result = b * h;
        System.out.println("Area do retangulo: " + result);

    }
}
