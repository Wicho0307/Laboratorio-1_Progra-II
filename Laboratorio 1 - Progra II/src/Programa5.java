import java.util.Scanner;

public class Programa5 {

    public static void ejecutar(Scanner teclado) {

        System.out.println("\n======================================");
        System.out.println("              PROGRAMA 5");
        System.out.println("======================================");

        System.out.print("¿Cuántas notas desea ingresar?: ");
        int cantidadNotas = Integer.parseInt(teclado.nextLine());

        double[] notas = new double[cantidadNotas];

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = Double.parseDouble(teclado.nextLine());
        }

        double promedio = calcularPromedio(notas);

        boolean aprobado = determinarAprobacion(promedio);

        System.out.printf("\nPromedio obtenido: %.2f%n", promedio);

        if (aprobado) {
            System.out.println("Resultado: estudiante aprobado.");
        } else {
            System.out.println("Resultado: estudiante reprobado.");
        }
    }

    public static double calcularPromedio(double[] notas) {

        double suma = 0;

        for (double nota : notas) {
            suma += nota;
        }

        return suma / notas.length;
    }

    public static boolean determinarAprobacion(double promedio) {

        return promedio >= 61;
    }
}