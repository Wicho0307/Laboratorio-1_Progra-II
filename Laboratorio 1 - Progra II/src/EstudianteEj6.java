public class EstudianteEj6 {
    private String nombre;
    private int edad;
    private double [] notas;

    public EstudianteEj6(String nombre, int edad, double [] notas) {
        this.nombre = nombre;
        this.edad = edad;
        this.notas = notas;
    }

    public double calcularPromedio() {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.printf("Promedio de notas: %.2f%n", calcularPromedio());
    }
}
