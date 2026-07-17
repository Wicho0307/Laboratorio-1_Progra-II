public class EstudianteEj7 extends Persona {
        private double promedio;

        public EstudianteEj7(String nombre, int edad, double promedio) {
            super(nombre, edad);
            this.promedio = promedio;
        }

        @Override
        public void mostrarInformacion() {
            super.mostrarInformacion();
            System.out.printf("Promedio de notas: %.2f%n", promedio);
        }
    }