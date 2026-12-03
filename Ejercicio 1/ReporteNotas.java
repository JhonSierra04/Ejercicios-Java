package org.example;

import java.util.Scanner;

public class ReporteNotas {

    /**
     * Devuelve un arreglo con las estadísticas del grupo:
     * posición 0: promedio, posición 1: nota menor, posición 2: nota mayor.
     */
    public static double[] reporte(double[] notas) {
        if (notas == null || notas.length == 0) {
            throw new IllegalArgumentException("Debe ingresar al menos una nota.");
        }

        double suma = 0;
        double menor = notas[0];
        double mayor = notas[0];

        for (double nota : notas) {
            suma += nota;
            if (nota < menor) {
                menor = nota;
            }
            if (nota > mayor) {
                mayor = nota;
            }
        }

        double promedio = suma / notas.length;
        return new double[] { promedio, menor, mayor };
    }

    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            System.out.print("¿Cuántos estudiantes hay en el grupo? ");
            if (!entrada.hasNextInt()) {
                System.out.println("Ingrese una cantidad entera válida.");
                return;
            }

            int cantidad = entrada.nextInt();
            if (cantidad <= 0) {
                System.out.println("La cantidad debe ser mayor que cero.");
                return;
            }

            double[] notas = new double[cantidad];
            for (int i = 0; i < notas.length; i++) {
                System.out.print("Nota del estudiante " + (i + 1) + ": ");
                if (!entrada.hasNextDouble()) {
                    System.out.println("Ingrese una nota numérica válida.");
                    return;
                }
                notas[i] = entrada.nextDouble();
            }

            double[] resultado = reporte(notas);
            System.out.printf("Promedio: %.2f%n", resultado[0]);
            System.out.printf("Nota menor: %.2f%n", resultado[1]);
            System.out.printf("Nota mayor: %.2f%n", resultado[2]);
        }
    }
}
