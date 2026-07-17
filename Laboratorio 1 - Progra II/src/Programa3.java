import java.util.Scanner;

public class Programa3 {

    public static void ejecutar(Scanner teclado) {

        System.out.println("======================================");
        System.out.println("              PROGRAMA 3");

        int [] notas = null;
        boolean notasIngresadas = false;
        int opcion;

        do {
            System.out.println("\n======================================");
            System.out.println("MENU DE OPCIONES DEL PROGRAMA 3");
            System.out.println("\nSeleccione una opción:");
            System.out.println("1. Ingresar notas");
            System.out.println("2. Mostrar suma de notas");
            System.out.println("3. Mostrar el promedio de las notas");
            System.out.println("4. Salir");

            System.out.print("Opción: ");
            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    System.out.print("\n¿Cuantas notas desea ingresar?: ");
                    int cantidadNotas = Integer.parseInt(teclado.nextLine());
                    
                    notas = new int[cantidadNotas];

                    for (int i = 0; i < cantidadNotas; i++) {
                        System.out.print("Ingrese la nota " + (i + 1) + ": ");
                        notas[i] = Integer.parseInt(teclado.nextLine());
                    }
                    notasIngresadas = true;
                    System.out.println("\nNotas ingresadas correctamente.");
                    break;

                case 2:
                    if (!notasIngresadas) {
                        System.out.println("\nDebe ingresar las notas primero.");
                    } else {
                        int suma = 0;
                        for (int nota : notas) {
                            suma += nota;
                        }
                        System.out.println("La suma de las notas ingresadas es: " + suma);
                    }
                    break;

                case 3:
                    if (notasIngresadas) {
                        int suma = 0;
                        for (int nota : notas) {
                            suma += nota;
                        }
                        int promedio = (int) ((double) suma / notas.length);
                        System.out.printf("\nEl promedio de las notas es: %d", promedio);
                    } else {
                        System.out.println("\nDebe ingresar las notas primero.");
                    }
                    break; 

                case 4:
                    System.out.println("\nSaliendo del programa 3...");
                    break;

                default:
                    System.out.println("\nOpción no válida. Seleccione un número del 1 al 4.");
            }

        } while (opcion != 4);
    }
}
