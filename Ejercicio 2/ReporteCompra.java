package org.example;

import java.util.Scanner;

public class ReporteCompra {

    /**
     * Devuelve las estadísticas de la compra:
     * posición 0: costo total, posición 1: producto más barato,
     * posición 2: producto más caro.
     */
    public static int[] reporte(int[] precios) {
        if (precios == null || precios.length == 0) {
            throw new IllegalArgumentException("La compra debe tener al menos un producto.");
        }

        int total = 0;
        int menor = precios[0];
        int mayor = precios[0];

        for (int precio : precios) {
            if (precio < 0) {
                throw new IllegalArgumentException("El precio de un producto no puede ser negativo.");
            }
            total += precio;
            if (precio < menor) {
                menor = precio;
            }
            if (precio > mayor) {
                mayor = precio;
            }
        }

        return new int[] { total, menor, mayor };
    }

    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            System.out.print("¿Cuántos productos compró el cliente? ");
            if (!entrada.hasNextInt()) {
                System.out.println("Ingrese una cantidad entera válida.");
                return;
            }

            int cantidad = entrada.nextInt();
            if (cantidad <= 0) {
                System.out.println("La cantidad debe ser mayor que cero.");
                return;
            }

            int[] precios = new int[cantidad];
            for (int i = 0; i < precios.length; i++) {
                System.out.print("Precio del producto " + (i + 1) + ": $ ");
                if (!entrada.hasNextInt()) {
                    System.out.println("Ingrese un precio entero válido.");
                    return;
                }
                precios[i] = entrada.nextInt();
                if (precios[i] < 0) {
                    System.out.println("El precio no puede ser negativo.");
                    return;
                }
            }

            int[] resultado = reporte(precios);
            System.out.println("\nEstadísticas de la compra:");
            System.out.println("Costo total: $" + resultado[0]);
            System.out.println("Producto más barato: $" + resultado[1]);
            System.out.println("Producto más caro: $" + resultado[2]);
        }
    }
}
