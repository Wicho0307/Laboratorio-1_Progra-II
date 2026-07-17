import java.util.Scanner;

public class Programa7 {

    public static void ejecutar(Scanner teclado) {

        System.out.println("======================================");
        System.out.println("              PROGRAMA 7");
        System.out.println("======================================");

        System.out.print("Seleccione una opción:\n1. Crear un estudiante\n2. Crear un docente\nOpción: ");
        int opcion = Integer.parseInt(teclado.nextLine());

        System.out.print("Ingrese el nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Ingrese la edad: ");
        int edad = Integer.parseInt(teclado.nextLine());

        switch (opcion) {
            case 1:
                System.out.print("Ingrese el promedio de notas: ");
                double promedio = Double.parseDouble(teclado.nextLine());
                Persona persona = new Persona(nombre, edad);

                persona = new EstudianteEj7(nombre, edad, promedio);
                persona.mostrarInformacion();
                break;

            case 2:
                System.out.print("Ingrese la especialidad: ");
                String especialidad = teclado.nextLine();

                System.out.print("Ingrese el salario: ");
                double salario = Double.parseDouble(teclado.nextLine());

                persona = new Docente(nombre, edad, especialidad, salario);
                persona.mostrarInformacion();
                break;

            default:
                System.out.println("Opción no válida. Por favor seleccione 1 o 2.");
        }
    }
}