package academy.javacore.SCRIBD.parte2;

import java.util.Scanner;

public class Ex30MDC {
    static void main(String[] args) {
        // Calcule o MDC de dois numeros inteiros usando o algoritimo de Euclides
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

            if(a < b) {
            int temp = a;
            a = b;
            b = temp;
        }

        while(b != 0){
            int temp = a % b;
            a = b;
            b = temp;
        }
        System.out.println(a);
    }
}
