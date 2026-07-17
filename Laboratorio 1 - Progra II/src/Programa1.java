import java.util.Scanner;

public class Programa1 {

    public static void ejecutar(Scanner teclado) {

        System.out.println("======================================");
        System.out.println("              PROGRAMA 1");
        System.out.println("======================================");

    String nombre;
    int edad;
    int nota;

    System.out.print("Ingrese el nombre: ");
        nombre = teclado.nextLine();

        System.out.print("Ingrese la edad: ");
        edad = Integer.parseInt(teclado.nextLine());

        System.out.print("Ingrese la nota: ");
        nota = Integer.parseInt(teclado.nextLine());

        if (edad >= 18)
        {
            if (nota >= 61) {
                System.out.println(nombre + " es mayor de edad y ha aprobado con una nota de " + nota);
            } else {
                System.out.println(nombre + " es mayor de edad y ha reprobado con una nota de " + nota);
            }
        } else {
            if (nota >= 61) {
                System.out.println(nombre + " es menor de edad y ha aprobado con una nota de " + nota);
            } else {
                System.out.println(nombre + " es menor de edad y ha reprobado con una nota de " + nota);
            }
        }
    }
}