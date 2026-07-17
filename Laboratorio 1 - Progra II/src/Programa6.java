import java.util.Scanner;

public class Programa6 {

    public static void ejecutar(Scanner teclado) {

        System.out.println("======================================");
        System.out.println("              PROGRAMA 6");
        System.out.println("======================================");

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = teclado.nextLine();
        
        System.out.print("Ingrese la edad del estudiante: ");
        int edad = Integer.parseInt(teclado.nextLine());
        
        System.out.print("¿Cuántas notas desea ingresar?: ");
        int cantidadNotas = Integer.parseInt(teclado.nextLine());

        double[] notas = new double[cantidadNotas];
        
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = Double.parseDouble(teclado.nextLine());
        }

        EstudianteEj6 estudiante = new EstudianteEj6(nombre, edad, notas);
        estudiante.mostrarInformacion();
    }
}