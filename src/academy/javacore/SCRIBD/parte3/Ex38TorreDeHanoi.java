package academy.javacore.SCRIBD.parte3;

public class Ex38TorreDeHanoi {

    static void hanoi(int nDiscos, char origem, char auxiliar, char destino) {
        if (nDiscos == 1) {
            System.out.println("Mover de " + origem + " para " + destino);

        } else {
            hanoi(nDiscos -1, origem, destino, auxiliar);
            System.out.println("Mover de " + origem + " para " + destino);
            hanoi(nDiscos -1, auxiliar, origem,destino);
        }
    }
    public static void main(String[] args) {
        // Implemente uma solução recursiva para o problema das Torres de Hanoi

        hanoi(2,'C', 'A', 'B');

    }
}
