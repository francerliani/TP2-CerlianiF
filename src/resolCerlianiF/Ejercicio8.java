package resolCerlianiF;

import java.util.Scanner;

public class Ejercicio8 {

    public static double kmNormal(double litros) {
        return (litros / 8) * 100;
    }

    public static double kmDesigual(double litros) {
        return (litros / (8 * 1.15)) * 100;
    }

    public static void ejecutar() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese litros de combustible: ");
        double litros = sc.nextDouble();

        System.out.println("Km en carretera normal: " + kmNormal(litros));
        System.out.println("Km en carretera desigual: " + kmDesigual(litros));
    }
}