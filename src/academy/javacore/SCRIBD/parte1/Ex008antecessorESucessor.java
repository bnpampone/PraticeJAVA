package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex008antecessorESucessor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Leia um numero inteiro e imprima o seu antecessor e seu sucessor
        System.out.println("Digite um numero inteiro");
        int num = sc.nextInt();
        int antecessor = num - 1;
        int sucessor = num + 1;
        System.out.println("Numero é: " + num);
        System.out.println("Antecessor: "+ antecessor);
        System.out.println("Sucessor: "+ sucessor);
    }
}
