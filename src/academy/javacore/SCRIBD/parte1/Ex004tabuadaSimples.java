package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex004tabuadaSimples {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Leia um inteiro e imprima sua tabuada do 1 ao 10

        System.out.println("Digite um numero de 1 a 10: ");
        int num = scanner.nextInt();
        System.out.println("Tabuada do Numero " + num);
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " * " + i + " = " + num * i);
        }
    }
}
