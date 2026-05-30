package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex005calculoDeMedia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Leia três notas e calcule a média aritimetica entre elas
        System.out.println("Digite as notas 1, 2 e 3 respectivamente:");
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        int num3 = scanner.nextInt();
        int media = (num1+ num2+num3)/3;
        System.out.println(media);


    }
}
