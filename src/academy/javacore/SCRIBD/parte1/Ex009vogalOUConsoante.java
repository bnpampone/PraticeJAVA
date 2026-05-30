package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex009vogalOUConsoante {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Leia uma unica letra e informe se ela é uma vogal ou uma cosoante

        System.out.print("Escreva uma unica letra: ");
        boolean isVogal = false;
        char x = Character.toLowerCase(sc.next().charAt(0));
        char vogais[] = {'a', 'e', 'i', 'o', 'u'};
        for(char elements : vogais){
            if(x == elements){
                isVogal = true;
                break;
            }
        }
        if (isVogal == true){
            System.out.println("É VOGAL");
        } else {
            System.out.println("NÃO VOGAL");
        }
    }
}
