import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double subtotal = 0;

        System.out.println("=== Cajero de Supermercado ===");
        System.out.println("Ingrese el precio de cada producto (ingrese un número negativo para finalizar).");

        while (true) {
            System.out.print("Precio del producto: ");
            double precio = sc.nextDouble();

            if (precio < 0) {
                break;
            }

            subtotal += precio;
        }

        System.out.print("¿El cliente es Jubilado? (S/N): ");
        String esJubilado = sc.next();

        double totalConDescuentos = subtotal;
        double descuentoPorMonto = 0;
        double descuentoJubilado = 0;

        // Descuento por superar los $20.000 de subtotal
        if (subtotal > 20000) {
            descuentoPorMonto = totalConDescuentos * 0.10;
            totalConDescuentos -= descuentoPorMonto;
        }

        // Descuento adicional acumulable para jubilados, sobre el total ya descontado
        if (esJubilado.equalsIgnoreCase("S")) {
            descuentoJubilado = totalConDescuentos * 0.15;
            totalConDescuentos -= descuentoJubilado;
        }

        double descuentoTotal = descuentoPorMonto + descuentoJubilado;

        System.out.println("=== Resumen de la compra ===");
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Descuento por monto (10%): $" + descuentoPorMonto);
        System.out.println("Descuento por jubilado (15%): $" + descuentoJubilado);
        System.out.println("Descuentos aplicados (total): $" + descuentoTotal);
        System.out.println("Total final a pagar: $" + totalConDescuentos);

        sc.close();
    }
}
