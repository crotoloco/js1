import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = sc.nextInt();

        // Buscar los 3 impares anteriores al número ingresado
        System.out.println("Los 3 números impares anteriores son:");
        int contador = 0;
        int actual = numero - 1;
        while (contador < 3) {
            if (actual % 2 != 0) {
                System.out.println(actual);
                contador++;
            }
            actual--;
        }

        // Buscar los 3 pares siguientes al número ingresado
        System.out.println("Los 3 números pares siguientes son:");
        contador = 0;
        actual = numero + 1;
        while (contador < 3) {
            if (actual % 2 == 0) {
                System.out.println(actual);
                contador++;
            }
            actual++;
        }

        sc.close();
    }
}
