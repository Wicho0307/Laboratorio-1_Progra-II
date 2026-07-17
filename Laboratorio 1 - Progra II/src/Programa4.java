import java.util.Scanner;

public class Programa4 {

    public static void ejecutar(Scanner teclado) {

        System.out.println("======================================");
        System.out.println("              PROGRAMA 4");

        int[] notas = null;
        boolean notasIngresadas = false;
        int opcion;

        do {
            System.out.println("\n======================================");
            System.out.println("MENÚ DE OPCIONES DEL PROGRAMA 4");
            System.out.println("======================================");
            System.out.println("1. Ingresar notas");
            System.out.println("2. Mostrar suma de notas");
            System.out.println("3. Mostrar promedio de las notas");
            System.out.println("4. Salir");

            opcion = leerEntero(teclado, "Seleccione una opción: ");

            switch (opcion) {

                case 1:
                    int cantidadNotas;

                    do {
                        cantidadNotas = leerEntero(
                            teclado,
                            "\n¿Cuántas notas desea ingresar?: "
                        );

                        if (cantidadNotas <= 0) {
                            System.out.println(
                                "Error: la cantidad de notas debe ser mayor que cero."
                            );
                        }

                    } while (cantidadNotas <= 0);

                    notas = new int[cantidadNotas];

                    for (int i = 0; i < notas.length; i++) {
                        notas[i] = leerEntero(
                            teclado,
                            "Ingrese la nota " + (i + 1) + ": "
                        );
                    }

                    notasIngresadas = true;

                    System.out.println(
                        "\nNotas ingresadas correctamente."
                    );
                    break;

                case 2:
                    if (!notasIngresadas) {
                        System.out.println(
                            "\nError: primero debe ingresar las notas."
                        );
                    } else {
                        int suma = calcularSuma(notas);

                        System.out.println(
                            "\nLa suma de las notas ingresadas es: " + suma
                        );
                    }
                    break;

                case 3:
                    if (!notasIngresadas) {
                        System.out.println(
                            "\nError: primero debe ingresar las notas."
                        );
                    } else {
                        int suma = calcularSuma(notas);
                        double promedio = (double) suma / notas.length;

                        System.out.printf(
                            "\nEl promedio de las notas es: %.2f%n",
                            promedio
                        );
                    }
                    break;

                case 4:
                    System.out.println(
                        "\nSaliendo del programa 4..."
                    );
                    break;

                default:
                    System.out.println(
                        "\nError: seleccione una opción válida del 1 al 4."
                    );
            }

        } while (opcion != 4);
    }

    public static int leerEntero(
        Scanner teclado,
        String mensaje
    ) {
        while (true) {
            try {
                System.out.print(mensaje);

                String entrada = teclado.nextLine();

                return Integer.parseInt(entrada);

            } catch (NumberFormatException error) {
                System.out.println(
                    "Entrada no válida. Debe ingresar un número entero."
                );
            }
        }
    }

    public static int calcularSuma(int[] notas) {
        int suma = 0;

        for (int nota : notas) {
            suma += nota;
        }

        return suma;
    }
}