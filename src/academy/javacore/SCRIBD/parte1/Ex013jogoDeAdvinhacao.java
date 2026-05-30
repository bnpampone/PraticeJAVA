package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Ex013jogoDeAdvinhacao {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Gere um numero aleatorio de 1 a 100, peçe ao usuario para advinhar e informe se o palpite é menor
        // ou maior que o numero secreto

        int number = ThreadLocalRandom.current().nextInt(1,101);
        System.out.println("Tente advinhar o NUMERO MISTERIOSO, entre 1 e 100: ");
        boolean question = false;
        while(!question){
            int numberUser = sc.nextInt();
            if (numberUser == number){
                System.out.println("ACERTOU o numero ERA " + number);
                break;
            } else if (numberUser < number) {
                System.out.println("Seu numero é **MENOR** que o NUMERO MISTERIOSO");
            } else {
                System.out.println("Seu numero é **MAIOR** que o NUMERO MISTERIOSO");
            }
        }
    }
}
