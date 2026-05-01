package resolCerlianiF;

import java.time.LocalDateTime;
import java.time.Duration;
public class Ejercicio5 {


    public static void ejecutar() {
    LocalDateTime parcial = LocalDateTime.of(2026, 6, 25, 19, 20);
    LocalDateTime ahora = LocalDateTime.now();

    Duration duracion = Duration.between(ahora, parcial);
    
    long dias = duracion.toDays();
    
    long semanas = dias / 7;

    System.out.println("Faltan " + dias + " días para el parcial.");
    System.out.println("Cantidad de clases aproximadas: " + semanas);
    }

}