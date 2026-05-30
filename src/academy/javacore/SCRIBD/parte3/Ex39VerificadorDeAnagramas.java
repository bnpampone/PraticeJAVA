package academy.javacore.SCRIBD.parte3;

import java.util.Arrays;
import java.util.Scanner;

public class Ex39VerificadorDeAnagramas {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String s1 = scanner.next().toLowerCase(); // AMOR
        String s2 = scanner.next().toLowerCase(); // RAMO
        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();
        int incrementar = 0;

        if (c1.length == c2.length) {
            for (int i = 0; i < c1.length - 1; i++) {
                for (int j = 0; j < c2.length - 1; j++) {
                    if (c1[j] > c1[j + 1]) {
                        char temp = c1[j];
                        c1[j] = c1[j + 1];
                        c1[j + 1] = temp;

                    }

                    if (c2[j] > c2[j + 1]) {
                        char temp = c2[j];
                        c2[j] = c2[j + 1];
                        c2[j + 1] = temp;
                    }
                }
            }

            for (int i = 0; i < c1.length; i++) {
                if (c1[i] == c2[i]) {
                    incrementar++;
                }
            }
            if (incrementar == c1.length) {
                System.out.println("É ANAGRAMA");
            } else {
                System.out.println("NÃO É ANAGRAMA");
            }
        } else {
            System.out.println("NÃO SÃO ANAGRAMAS");
        }
    }
}
