import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la temperatura en grados Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheit = celsius * 1.8 + 32;

        System.out.println(celsius + " °C equivalen a " + fahrenheit + " °F");

        sc.close();
    }
}
