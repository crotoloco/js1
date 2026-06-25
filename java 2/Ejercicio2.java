import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese N1: ");
        int n1 = sc.nextInt();
        System.out.print("Ingrese N2: ");
        int n2 = sc.nextInt();
        System.out.print("Ingrese N3: ");
        int n3 = sc.nextInt();

        if (n1 == n2) {
            int resultado = n1 + n2 + n3;
            System.out.println("N1 = N2 -> Resultado de N1 + N2 + N3 = " + resultado);
        } else if (n1 < n2) {
            int resultado = n1 * n2;
            System.out.println("N1 < N2 -> Resultado de N1 * N2 = " + resultado);
        } else {
            double resultado = ((double) n1 / n2) * n3;
            System.out.println("N1 > N2 -> Resultado de (N1 / N2) * N3 = " + resultado);
        }

        sc.close();
    }
}
