package academy.javacore.SCRIBD.parte1;

public class Ex011somaDe1a100 {
    static void main(String[] args) {
        // Calcule a soma de todos os numeros de 1 a 100
        int soma = 0;
        for (int i = 1; i <= 100; i++) {
            soma+= i;
        }
        System.out.println(soma);
    }
}
