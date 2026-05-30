package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex018contadorDeVogais {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int vowelCounter = 0;
        System.out.print("Informe uma palavra para saber o numero de vogais presentes: ");
        String text = sc.nextLine();
        // Conte e exiba o numero de vogais em uma String fornecida
        for (int i = 0; i < text.length(); i++) {
            text.toLowerCase();
            if(text.charAt(i) == 'a' || text.charAt(i) == 'e' || text.charAt(i) == 'i' || text.charAt(i) == 'o' || text.charAt(i) == 'u'){
                vowelCounter += 1;
            }
        }
        System.out.println("Numero de Vogais: " + vowelCounter);
    }
}
