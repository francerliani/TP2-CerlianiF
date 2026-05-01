package resolCerlianiF;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class Ejercicio6 {

    public static void ejecutar() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su fecha de nacimiento (yyyy-MM-dd): ");
        LocalDate nacimiento = LocalDate.parse(sc.nextLine());

        LocalDate hoy = LocalDate.now();

        LocalDate proximoCumple = nacimiento.withYear(hoy.getYear());

        if (proximoCumple.isBefore(hoy) || proximoCumple.isEqual(hoy)) {
            proximoCumple = proximoCumple.plusYears(1);
        }

        Period periodo = Period.between(hoy, proximoCumple);

        System.out.println("Faltan " + periodo.getDays() + " días para tu próximo cumpleaños.");
    }
}