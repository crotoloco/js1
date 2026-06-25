import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double sumaAptas = 0;
        int cantidadAptas = 0;
        int cantidadNoAptas = 0;

        System.out.println("Ingrese las longitudes de las piezas (ingrese 0 para terminar):");

        while (true) {
            System.out.print("Longitud: ");
            double longitud = sc.nextDouble();

            if (longitud == 0) {
                break;
            }

            if (longitud >= 25 && longitud <= 30) {
                sumaAptas += longitud;
                cantidadAptas++;
            } else {
                cantidadNoAptas++;
            }
        }

        System.out.println("Cantidad de piezas no aptas: " + cantidadNoAptas);

        if (cantidadAptas > 0) {
            double promedio = sumaAptas / cantidadAptas;
            System.out.println("Promedio de longitud de las piezas aptas: " + promedio);
        } else {
            System.out.println("No se ingresaron piezas aptas.");
        }

        sc.close();
    }
}
