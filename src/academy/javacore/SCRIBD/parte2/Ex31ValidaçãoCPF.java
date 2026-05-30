package academy.javacore.SCRIBD.parte2;

import java.util.Scanner;

public class Ex31ValidaçãoCPF {
    static void main(String[] args) {
        // Desenvolva um progama que verifique uma String de CPF, contem 11 digitos numericos

        Scanner scanner = new Scanner(System.in);
        String cpf = scanner.next();
        int incrementador = 0;
        for (int i = 0; i < cpf.length(); i++) {
            if (!Character.isDigit(cpf.charAt(i))) {
                break;
            }
            if (Character.isDigit(cpf.charAt(i))) {
                    incrementador++;
            }
            }
        if(incrementador == 11){
            System.out.println("CPF CONTEM 11 DIGITOS");
        } else {
            System.out.println("NAO É CPF");
        }
        }
}

