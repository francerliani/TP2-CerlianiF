package resolCerlianiF;

import java.util.Scanner;

public class Ejercicio10 {

    public static String resultado(double nota) {
        if (nota < 5) return "Suspenso";
        else if (nota < 7) return "Bien";
        else if (nota < 9) return "Notable";
        else return "Sobresaliente";
    }

    public static void ejecutar() {

        Scanner sc = new Scanner(System.in);

        String[] nombres = new String[10];
        double[] notas = new double[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Nombre: ");
            nombres[i] = sc.nextLine();

            System.out.print("Nota: ");
            notas[i] = Double.parseDouble(sc.nextLine());
        }

        for (int i = 0; i < 10; i++) {
            System.out.println(nombres[i] + " - " + notas[i] + " - " + resultado(notas[i]));
        }
    }
}
