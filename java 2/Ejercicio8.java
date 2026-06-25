import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numeroSecreto = 54;
        int intentosMaximos = 8;
        boolean acerto = false;

        System.out.println("¡Adiviná el número secreto entre 1 y 100!");
        System.out.println("Tenés " + intentosMaximos + " intentos.");

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            System.out.print("Intento " + intento + " de " + intentosMaximos + ". Ingresá un número: ");
            int numeroUsuario = sc.nextInt();

            int diferencia = Math.abs(numeroUsuario - numeroSecreto);

            if (diferencia == 0) {
                System.out.println("¡Felicitaciones! ¡Adivinaste el número secreto!");
                acerto = true;
                break;
            } else if (diferencia < 10) {
                System.out.println("¡Caliente!");
            } else {
                System.out.println("Frío");
            }
        }

        if (!acerto) {
            System.out.println("Se acabaron los intentos. El número secreto era: " + numeroSecreto);
        }

        sc.close();
    }
}
