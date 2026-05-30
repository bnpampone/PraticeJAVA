package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex019verificadorDePolindromo {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Receba uma palavra e informe se ela é um palindromo ou não (ELA SE LE DA MESMA FORMA DE TRÁS PRA FRENTE)
        String text = scanner.nextLine();
        String compareText = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            compareText += (text.charAt(i));
        }
        if(text.equals(compareText)){
            System.out.println("É UM PALINDROMO --> ");
        } else System.out.println("NÃO É UM PALINDROMO");
    }
}
