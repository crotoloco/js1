import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final double CAPACIDAD_MAXIMA = 1500;
        double pesoActual = 0;

        System.out.println("=== Validador de carga del camión ===");
        System.out.println("Capacidad máxima: " + CAPACIDAD_MAXIMA + " kg");
        System.out.println("Ingrese el peso de cada caja (ingrese un número negativo para finalizar la carga).");

        while (true) {
            System.out.print("Peso de la caja (kg): ");
            double peso = sc.nextDouble();

            if (peso < 0) {
                System.out.println("Carga finalizada por el operario.");
                break;
            }

            if (pesoActual + peso > CAPACIDAD_MAXIMA) {
                double espacioDisponible = CAPACIDAD_MAXIMA - pesoActual;
                System.out.println("¡ALERTA! No se puede cargar esta caja: se excede la capacidad máxima.");
                System.out.println("Espacio disponible actual: " + espacioDisponible + " kg");
            } else {
                pesoActual += peso;
                System.out.println("Caja cargada. Peso total actual: " + pesoActual + " kg");
            }
        }

        System.out.println("=== Resumen final ===");
        System.out.println("Peso total cargado: " + pesoActual + " kg");
        System.out.println("Espacio disponible restante: " + (CAPACIDAD_MAXIMA - pesoActual) + " kg");

        sc.close();
    }
}
