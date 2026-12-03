package org.example;

import java.util.Scanner;

public class ReporteCarrera {

    /**
     * Devuelve los datos de la carrera:
     * posición 0: cantidad de participantes, posición 1: menor tiempo,
     * posición 2: mayor tiempo.
     */
    public static int[] reporte(int[] tiempos) {
        if (tiempos == null || tiempos.length == 0) {
            throw new IllegalArgumentException("Debe haber al menos un participante.");
        }

        int menorTiempo = tiempos[0];
        int mayorTiempo = tiempos[0];

        for (int tiempo : tiempos) {
            if (tiempo <= 0) {
                throw new IllegalArgumentException("El tiempo debe ser mayor que cero.");
            }
            if (tiempo < menorTiempo) {
                menorTiempo = tiempo;
            }
            if (tiempo > mayorTiempo) {
                mayorTiempo = tiempo;
            }
        }

        return new int[] { tiempos.length, menorTiempo, mayorTiempo };
    }

    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            System.out.print("¿Cuántos competidores participaron? ");
            if (!entrada.hasNextInt()) {
                System.out.println("Ingrese una cantidad entera válida.");
                return;
            }

            int cantidad = entrada.nextInt();
            if (cantidad <= 0) {
                System.out.println("La cantidad debe ser mayor que cero.");
                return;
            }

            int[] tiempos = new int[cantidad];
            for (int i = 0; i < tiempos.length; i++) {
                System.out.print("Tiempo del competidor " + (i + 1) + ": ");
                if (!entrada.hasNextInt()) {
                    System.out.println("Ingrese un tiempo entero válido.");
                    return;
                }
                tiempos[i] = entrada.nextInt();
                if (tiempos[i] <= 0) {
                    System.out.println("El tiempo debe ser mayor que cero.");
                    return;
                }
            }

            int[] resultado = reporte(tiempos);
            System.out.println("\nResultados de la carrera:");
            System.out.println("Cantidad de participantes: " + resultado[0]);
            System.out.println("Menor tiempo (primer lugar): " + resultado[1]);
            System.out.println("Mayor tiempo (último lugar): " + resultado[2]);
        }
    }
}
