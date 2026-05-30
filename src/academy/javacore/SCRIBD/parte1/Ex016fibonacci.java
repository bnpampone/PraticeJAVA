package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex016fibonacci {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Gere e imprima os N primeiros numeros da sequencia de fibonnanci, N é informado pelo usuario

        int n = scanner.nextInt();
        int a = 0;
        int b = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int result = a+b;
            a = b;
            b = result;
        }
    }
}
