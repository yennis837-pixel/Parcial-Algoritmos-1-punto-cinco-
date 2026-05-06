import java.util.Scanner;

public class TanqueoEds {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        // 1) DECLARACIÓN DE VARIABLES
        String operador;
        char tipoCombustible;
        double galones;
        double precioGalon;
        double subtotal;
        double iva;
        double total;
        double promedio;
        final double PORCENTAJE_IVA = 0.19;  // 19%

        // 2) ENTRADA DE DATOS
        System.out.print("Nombre del operador: ");
        operador = lector.nextLine();

        System.out.print("Inicial del tipo de combustible (C/E/A): ");
        tipoCombustible = lector.next().charAt(0);

        System.out.print("Cantidad de galones: ");
        galones = lector.nextDouble();

        System.out.print("Precio por galón (COP): ");
        precioGalon = lector.nextDouble();

        // 3) PROCESO
        subtotal = galones * precioGalon;
        iva = subtotal * PORCENTAJE_IVA;
        total = subtotal + iva;
        promedio = total / galones;

        // 4) SALIDA
        System.out.print("\n--- RECIBO TANQUEO AGROCASANARE ---\n");
        System.out.print("Operador: " + operador + "\n");
        System.out.print("Tipo de combustible: " + tipoCombustible + "\n");
        System.out.print("Galones tanqueados: " + galones + "\n");
        System.out.print("Precio por galón: $" + precioGalon + "\n");
        System.out.print("Subtotal: $" + subtotal + "\n");
        System.out.print("IVA (19%): $" + iva + "\n");
        System.out.print("Total a pagar: $" + total + "\n");
        System.out.print("Promedio costo/galón con IVA: $" + promedio + "\n");
        System.out.print("________________________________________");

        lector.close();
    }
}