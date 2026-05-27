package com.jmcom.icc303.ejercicios.algoritmos_clasicos;

public class MultiplicacionMatrices {
    public static void main(String[] args) {

        int[][] matrizA = {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15},
                {16, 17, 18, 19, 20},
                {21, 22, 23, 24, 25}
        };

        int[][] matrizB = {
                {5, 4, 3, 2, 1},
                {10, 9, 8, 7, 6},
                {15, 14, 13, 12, 11},
                {20, 19, 18, 17, 16},
                {25, 24, 23, 22, 21}
        };

        System.out.println("MULTIPLICACIÓN DE MATRICES");

        long inicio = System.nanoTime();

        try {
            int[][] resultado = multiplicar(matrizA, matrizB);

            long fin = System.nanoTime();
            double tiempoMs = (fin - inicio) / 1_000_000.0;

            System.out.println("Multiplicación exitosa.");
            imprimirMatriz(resultado);
            System.out.println("Tiempo de ejecución: " + tiempoMs + " ms\n");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static int[][] multiplicar(int[][] A, int[][] B) {
        int filasA = A.length;
        int columnasA = A[0].length;
        int filasB = B.length;
        int columnasB = B[0].length;

        if (columnasA != filasB) {
            throw new IllegalArgumentException("Las columnas de A (" + columnasA + ") no coinciden con las filas de B (" + filasB + "). No se pueden multiplicar.");
        }

        int[][] resultado = new int[filasA][columnasB];

        for (int i = 0; i < filasA; i++) {
            for (int j = 0; j < columnasB; j++) {
                for (int k = 0; k < columnasA; k++) {
                    resultado[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return resultado;
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.printf("%6d ", valor);
            }
            System.out.println();
        }
    }
}