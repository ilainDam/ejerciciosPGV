package org.example.ejerciciospgv;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.IntStream;

public class MultiplicarMatrices {
    public static double[][] generarMatriz(int dim, double
            maxValor) {
        DecimalFormatSymbols dfs = new
                DecimalFormatSymbols(Locale.US);
        DecimalFormat df = new DecimalFormat("#.00", dfs);
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        double[][] m = new double[dim][dim];
        for (int i = 0; i < dim; i++) {
            for (int j = 0; j < dim; j++) {
                double raw = rnd.nextDouble() * maxValor;
                String s = df.format(raw);
                m[i][j] = Double.parseDouble(s);
            }
        }
        return m;
    }

    public static double[][]
    multiplicacionSecuencial(double[][] a, double[][] b) {
        final int n = a.length;
        double[][] c = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                double suma = 0.0;
                for (int k = 0; k < n; k++) {
                    suma += a[i][k] * b[k][j];
                }
                c[i][j] = suma;
            }
        }
        return c;
    }

    public static double[][] multiplicacionParalela(double[][]
                                                            a, double[][] b) {
        final int n = a.length;
        double[][] c = new double[n][n];
        IntStream.range(0, n).parallel().forEach(i -> {
            for (int j = 0; j < n; j++) {
                double suma = 0.0;
                for (int k = 0; k < n; k++) {
                    suma += a[i][k] * b[k][j];
                }
                c[i][j] = suma;
            }
        });
        return c;
    }

    public static void imprimirMatriz(double[][] m) {
        DecimalFormatSymbols dfs = new
                DecimalFormatSymbols(Locale.US);
        DecimalFormat df = new DecimalFormat("#.00", dfs);
        final int filas = m.length;
        final int cols = m[0].length;
        for (int i = 0; i < filas; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < cols; j++) {
                String valorForm = df.format(m[i][j]);
                sb.append(String.format("%15s", valorForm));
            }
            System.out.println(sb);
        }
    }

    public static void main(String[] args) {
        final int DIM = 900;
        final double MAX_VAL = 1000;
        System.out.println("Generando matrices de " + DIM + "x"
                + DIM + " ...");
        long tgen1 = System.nanoTime();
        double[][] A = generarMatriz(DIM, MAX_VAL);
        double[][] B = generarMatriz(DIM, MAX_VAL);
        long tgen2 = System.nanoTime();
        System.out.printf("Generación matrices: %.2f ms%n",
                (tgen2 - tgen1) / 1e6);
        System.out.println("Ejecutando multiplicación Paralela...");
        long tpStart = System.nanoTime();
        double[][] resultadoPar = multiplicacionParalela(A, B);
        long tpEnd = System.nanoTime();
        double tiempoParMs = (tpEnd - tpStart) / 1e6;
        System.out.printf("Tiempo Paralelo: %.2f ms%n",
                tiempoParMs);
        System.out.println("Ejecutando multiplicación Secuencial ...");
        long tsStart = System.nanoTime();
        double[][] resultadoSeq = multiplicacionSecuencial(A,
                B);
        long tsEnd = System.nanoTime();
        double tiempoSeqMs = (tsEnd - tsStart) / 1e6;
        System.out.printf("Tiempo Secuencial: %.2f ms%n",
                tiempoSeqMs);
        boolean iguales = true;
        outer:
        for (int i = 0; i < Math.min(5, DIM); i++) {
            for (int j = 0; j < Math.min(5, DIM); j++) {
                if (Math.abs(resultadoPar[i][j] -
                        resultadoSeq[i][j]) > 1e-6) {
                    iguales = false;
                    break outer;
                }
            }
        }
        System.out.println("Comprobación (primeras 5x5): resultados PAR y SEQ" + (iguales ? " coinciden" : " NO coinciden"));
        System.out.println("Imprimiendo la matriz resultado (formato:2 decimales, columnas justificadas) ...");
        imprimirMatriz(resultadoPar);
        System.out.println();
        System.out.printf("Resumen: Paralelo = %.2f ms | Secuencial = % .2fms % n", tiempoParMs, tiempoSeqMs);
    }
}