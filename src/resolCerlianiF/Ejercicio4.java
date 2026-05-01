package resolCerlianiF;

import java.time.LocalDate;

public class Ejercicio4 {

    public static void ejecutar() {
        LocalDate nacimiento = LocalDate.of(1991, 10, 19);
        System.out.println("Naciste un: " + nacimiento.getDayOfWeek());
    }
}