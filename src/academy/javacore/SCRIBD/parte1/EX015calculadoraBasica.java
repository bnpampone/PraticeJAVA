package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class EX015calculadoraBasica {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Faça uma calculadora que leia dois numeros e um operador (+ - / *)
        System.out.println("Digite o Numero1 e Numero2, e escolha um operador (+ - / *) ");
        double number1 = sc.nextDouble();
        double number2 = sc.nextDouble();
        char operator = sc.next().charAt(0);
        double result = 0;

        switch(operator){
            case '+':
                result = number1 + number2;
                System.out.println(result);
                break;
            case '-':
                result = number1 - number2;
                System.out.println(result);
                break;
            case '/':
                result = number1 / number2;
                System.out.println(result);
                break;
            case '*':
                result = number1 * number2;
                System.out.println(result);
                break;
            default:
                System.out.println("Operador Invalido");
        }
    }
}
