import java.util.Scanner;

public class Programa2 {

    public static void ejecutar(Scanner teclado) {

        System.out.println("======================================");
        System.out.println("              PROGRAMA 2");
        System.out.println("======================================");

        int [] notas = new int [10];
        int suma = 0;

        System.out.println("Ingresa 10 notas para calcular el promedio: ");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = Integer.parseInt(teclado.nextLine());
            suma += notas[i];
        }

        double promedio = (double) suma / notas.length;
        int NotaMayor = (int) notas[0];
        int NotaMenor = (int) notas[0];

        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > NotaMayor) {
                NotaMayor = (int) notas[i];
            }
            if (notas[i] < NotaMenor) {
                NotaMenor = (int) notas[i];
            }
        }

        System.out.println("El promedio de las notas es: " + promedio);
        System.out.println("La nota mas alta es: " + NotaMayor);
        System.out.println("La nota mas baja es: " + NotaMenor);
    }
}