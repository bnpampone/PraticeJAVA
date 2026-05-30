package academy.javacore.SCRIBD.parte3;

public class Ex32SomaMatrizes {
    static void main(String[] args) {
        // Escreva um progama que some duas matrizes da mesma dimensão

        int[][] matriz1 = {{1,2}, {4,8}};
        int[][] matriz2 = {{20,5}, {10,3}};
        int[][] matrizResultante = new int[2][2];

        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[i].length; j++) {
                matrizResultante[i][j] = matriz1[i][j] + matriz2[i][j];
            }
        }
        for (int i = 0; i < matrizResultante.length; i++) {
            for (int j = 0; j < matrizResultante[i].length; j++) {
                System.out.println(matrizResultante[i][j]);
            }
        }
    }
}
