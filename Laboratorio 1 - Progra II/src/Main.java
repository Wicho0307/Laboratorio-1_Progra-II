import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int opcion = -1;

        do {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(teclado.nextLine());

                switch (opcion) {
                    case 1:
                        Programa1.ejecutar(teclado);
                        break;

                    case 2:
                        Programa2.ejecutar(teclado);
                        break;

                    case 3:
                        Programa3.ejecutar(teclado);
                        break;

                    case 4:
                        Programa4.ejecutar(teclado);
                        break;

                    case 5:
                        Programa5.ejecutar(teclado);
                        break;

                    case 6:
                        Programa6.ejecutar(teclado);
                        break;

                    case 7:
                        Programa7.ejecutar(teclado);
                        break;

                    case 0:
                        System.out.println("\nPrograma finalizado.");
                        break;

                    default:
                        System.out.println(
                            "\nOpción no válida. Seleccione un número del 0 al 7."
                        );
                }

            } catch (NumberFormatException error) {
                System.out.println("\nDebe ingresar solamente un número.");
                opcion = -1;
            }

            if (opcion != 0) {
                System.out.println("\nPresione Enter para regresar al menú...");
                teclado.nextLine();
            }

        } while (opcion != 0);

        teclado.close();
    }

    public static void mostrarMenu() {
        System.out.println("       LABORATORIO 1 - PROGRA II");
        System.out.println("======================================");
        System.out.println("1. Ejecutar programa 1");
        System.out.println("2. Ejecutar programa 2");
        System.out.println("3. Ejecutar programa 3");
        System.out.println("4. Ejecutar programa 4");
        System.out.println("5. Ejecutar programa 5");
        System.out.println("6. Ejecutar programa 6");
        System.out.println("7. Ejecutar programa 7");
        System.out.println("0. Salir");
    }
}