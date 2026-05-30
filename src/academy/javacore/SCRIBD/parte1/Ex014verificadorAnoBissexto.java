package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex014verificadorAnoBissexto {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Leia um ano fornecido pelo usuario e informe se ele é bissexto
        System.out.println("Digite um Numero para saber se É ou NÃO BISSEXTO: ");
        int yearNumber = sc.nextInt();
        if(yearNumber % 4 == 0 && yearNumber % 100 != 0){
            System.out.println("É BISSEXTO");
        } else if (yearNumber % 400 == 0) {
                System.out.println("É BISSEXTO");
            } else System.out.println("NÃO BISSEXTO");

    }
}
