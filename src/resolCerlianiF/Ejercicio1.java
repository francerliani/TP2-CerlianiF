package resolCerlianiF;

import java.time.LocalDateTime;
import java.util.Scanner;


public class Ejercicio1 {



    public static void ejecutar() {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el primer LocalDateTime (formato: 2024-05-10T15:30): ");
        String texto1 = sc.nextLine();

        System.out.println("Ingrese el segundo LocalDateTime (formato: 2026-04-28T17:00): ");
        String texto2 = sc.nextLine();

        LocalDateTime fecha1 = LocalDateTime.parse(texto1);
        LocalDateTime fecha2 = LocalDateTime.parse(texto2);
        if (fecha1.isAfter(fecha2)) {
            System.out.println("El primer LocalDateTime es mayor.");
        } else if (fecha2.isAfter(fecha1)) {
            System.out.println("El segundo LocalDateTime es mayor.");
        } else {
            System.out.println("Ambos LocalDateTime son iguales.");
        }
        
    }
}


//Ingresa por consola dos LocalDateTime y determine cuál es mayor

