public class Docente extends Persona {
        private String especialidad;
        private double salario;

        public Docente(String nombre, int edad, String especialidad, double salario) {
            super(nombre, edad);
            this.especialidad = especialidad;
            this.salario = salario;
        }

        @Override
        public void mostrarInformacion() {
            super.mostrarInformacion();
            System.out.println("Especialidad: " + especialidad);
            System.out.printf("Salario: Q %.2f%n", salario);
        }
    }
