package com.jmcom.icc303.ejercicios.algoritmos_clasicos;

public class EliminacionGaussiana {

    public static void main(String[] args) {

        double[][] matrizAumentada = {
                { 2,  1, -1,  2,  5},
                { 4,  5, -3,  6,  9},
                {-2,  5, -2,  6,  4},
                { 4, 11, -4,  8,  2}
        };

        System.out.println("ELIMINACIÓN GAUSSIANA");

        long inicio = System.nanoTime();

        try {
            double[] soluciones = resolverSecuencial(matrizAumentada);

            long fin = System.nanoTime();
            double tiempoMs = (fin - inicio) / 1_000_000.0;

            System.out.println("Soluciones del sistema:");
            for (int i = 0; i < soluciones.length; i++) {
                System.out.printf("X%d = %.4f\n", (i + 1), soluciones[i]);
            }
            System.out.println("Tiempo de ejecución: " + tiempoMs + " ms\n");

        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static double[] resolverSecuencial(double[][] matriz) {
        int N = matriz.length;

        if (matriz[0].length != N + 1) {
            throw new IllegalArgumentException("La matriz debe ser de tamaño Nx(N+1) para ser un sistema de ecuaciones válido.");
        }

        for (int k = 0; k < N; k++) {
            int max = k;
            for (int i = k + 1; i < N; i++) {
                if (Math.abs(matriz[i][k]) > Math.abs(matriz[max][k])) {
                    max = i;
                }
            }

            double[] temp = matriz[k];
            matriz[k] = matriz[max];
            matriz[max] = temp;

            if (Math.abs(matriz[k][k]) <= 1e-10) {
                throw new ArithmeticException("La matriz es singular o el sistema no tiene una solución única.");
            }

            for (int i = k + 1; i < N; i++) {
                double factor = matriz[i][k] / matriz[k][k];
                for (int j = k; j <= N; j++) {
                    matriz[i][j] -= factor * matriz[k][j];
                }
            }
        }

        double[] soluciones = new double[N];
        for (int i = N - 1; i >= 0; i--) {
            double suma = 0.0;
            for (int j = i + 1; j < N; j++) {
                suma += matriz[i][j] * soluciones[j];
            }
            soluciones[i] = (matriz[i][N] - suma) / matriz[i][i];
        }

        return soluciones;
    }

}
