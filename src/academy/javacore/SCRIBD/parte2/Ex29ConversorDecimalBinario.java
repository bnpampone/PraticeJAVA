package academy.javacore.SCRIBD.parte2;

import java.util.Scanner;

public class Ex29ConversorDecimalBinario {
    static void main(String[] args) {
        // Receba um numero e faça a conversão de um decimal para sua representação em binario
        Scanner scanner = new Scanner(System.in);

        int decimalNumber = scanner.nextInt();
        int decimalResultNumber = 0;
        String resultado = "";
        while(decimalNumber > 0){
            if(decimalNumber % 2 == 0){
                resultado += "0";
            } else {
                resultado += "1";
            }
            decimalNumber = decimalNumber / 2;
        }
        for (int i = resultado.length() - 1; i >= 0; i--) {
            System.out.print(resultado.charAt(i));
        }

    }
}
