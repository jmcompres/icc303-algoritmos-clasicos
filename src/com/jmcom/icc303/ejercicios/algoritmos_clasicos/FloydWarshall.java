package com.jmcom.icc303.ejercicios.algoritmos_clasicos;

import java.util.ArrayList;
import java.util.List;

public class FloydWarshall {

    // Divido entre 2 para evitar overflow al sumar INF + peso
    final static int INF = Integer.MAX_VALUE / 2;

    static class Arista {
        int destino;
        int peso;

        public Arista(int destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    public static void main(String[] args) {

        int numCiudades = 5;
        List<List<Arista>> grafo = new ArrayList<>();

        for (int i = 0; i < numCiudades; i++) {
            grafo.add(new ArrayList<>());
        }

        grafo.get(0).add(new Arista(1, 3));
        grafo.get(0).add(new Arista(2, 8));
        grafo.get(0).add(new Arista(4, -4));

        grafo.get(1).add(new Arista(3, 1));
        grafo.get(1).add(new Arista(4, 7));

        grafo.get(2).add(new Arista(1, 4));

        grafo.get(3).add(new Arista(0, 2));
        grafo.get(3).add(new Arista(2, -5));

        grafo.get(4).add(new Arista(3, 6));

        //ciclo negativo
        //grafo.get(1).add(new Arista(1, -2));

        System.out.println("FLOYD-WARSHALL");

        long inicio = System.nanoTime();

        try {
            int[][] distancias = resolver(grafo);

            long fin = System.nanoTime();
            double tiempoMs = (fin - inicio) / 1_000_000.0;

            System.out.println("Matriz de distancias más cortas:");
            imprimirMatriz(distancias);
            System.out.println("Tiempo de ejecución: " + tiempoMs + " ms\n");

        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static int[][] resolver(List<List<Arista>> listaAdyacencia) {
        int numCiudades = listaAdyacencia.size();
        int[][] distancias = new int[numCiudades][numCiudades];

        for (int i = 0; i < numCiudades; i++) {
            for (int j = 0; j < numCiudades; j++) {
                if (i == j) {
                    distancias[i][j] = 0;
                } else {
                    distancias[i][j] = INF;
                }
            }
        }

        for (int i = 0; i < numCiudades; i++) {
            for (Arista arista : listaAdyacencia.get(i)) {
                distancias[i][arista.destino] = arista.peso;
            }
        }

        for (int k = 0; k < numCiudades; k++) {
            for (int i = 0; i < numCiudades; i++) {
                for (int j = 0; j < numCiudades; j++) {
                    if (distancias[i][k] + distancias[k][j] < distancias[i][j]) {
                        distancias[i][j] = distancias[i][k] + distancias[k][j];
                    }
                }
            }
        }

        // Si la distancia de un nodo hacia sí mismo es menor que 0, hay un ciclo negativo
        for (int i = 0; i < numCiudades; i++) {
            if (distancias[i][i] < 0) {
                throw new IllegalStateException("Se ha detectado un ciclo de peso negativo en el nodo " + i + ".");
            }
        }

        return distancias;
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] >= INF - 10000) {
                    System.out.print("   INF ");
                } else {
                    System.out.printf("%6d ", matriz[i][j]);
                }
            }
            System.out.println();
        }
    }

}
