package academy.javacore.SCRIBD.parte3;

public class Ex33MultipliqueDuasMatrizesCompativeis {
    static void main(String[] args) {
        double[][] matriz1 = {{1, 2}, {1, 5}};
        double[][] matriz2 = {{-5, 10}, {4, 5}};
        double[][] matrizResultante = new double[2][2];

        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[i].length; j++) {
                matrizResultante[i][j] = matriz1[i][j] * matriz2[i][j];
            }
        }
        for (int i = 0; i < matrizResultante.length; i++) {
            for (int j = 0; j < matrizResultante[i].length; j++) {
                System.out.print(matrizResultante[i][j] + " ");
            }
        }
    }
}