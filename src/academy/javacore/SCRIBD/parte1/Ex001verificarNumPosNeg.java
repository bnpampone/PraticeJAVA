package academy.javacore.SCRIBD.parte1;

import java.util.Scanner;

public class Ex001verificarNumPosNeg {
    public static void main(String[] args){
        // Verifique se um numero é positivo, negativo ou zero
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o numero:");
        int num = scanner.nextInt();

        if(num > 0){
            System.out.println("POSITIVO");
        }
        else if(num < 0){
            System.out.println("NEGATIVO");
        } else{
            System.out.println("ZERO");
        }
    }
}
