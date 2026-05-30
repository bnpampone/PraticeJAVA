package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex010calculoDeQuadrado {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Leia um numero e calcule o seu quadrado

        System.out.print("Digite um numero: ");
        double number = sc.nextDouble();
        double result = number*number;
        System.out.println(result);
    }
}
