package resolCerlianiF;

import java.time.LocalDate;
import java.util.Scanner;

    public class Ejercicio2 {

        public static void ejecutar() {

        System.out.print("Ingrese su fecha de nacimiento (formato: 2000-05-10): ");
        String texto = sc.nextLine();

        LocalDate fechaNacimiento = LocalDate.of(1991, 10, 19);
        LocalDate fechaActual = LocalDate.now();
        long diasPasados = 0;
        while (fechaNacimiento.isBefore(fechaActual)) {
        fechaNacimiento = fechaNacimiento.plusDays(1);
        diasPasados++;
    }
   
    System.out.println("Días pasados: " + diasPasados);
    }
}

