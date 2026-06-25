import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el presupuesto anual del hospital: ");
        double presupuesto = sc.nextDouble();

        double ginecologia = presupuesto * 0.50;
        double traumatologia = presupuesto * 0.30;
        double pediatria = presupuesto * 0.20;

        System.out.println("Presupuesto para Ginecología (50%): " + ginecologia);
        System.out.println("Presupuesto para Traumatología (30%): " + traumatologia);
        System.out.println("Presupuesto para Pediatría (20%): " + pediatria);

        sc.close();
    }
}
