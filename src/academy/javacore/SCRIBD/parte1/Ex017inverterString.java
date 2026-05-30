package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex017inverterString {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Receba uma String e retorne o seu inverso
        System.out.println("Informe uma palavra para descobrir o seu inverso");
        String text = sc.nextLine();
        for (int i = text.length() - 1; i >= 0; i--) {
            System.out.print(text.charAt(i));
        }
    }
}
