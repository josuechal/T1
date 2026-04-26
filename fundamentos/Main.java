package fundamentos;

public class Main {
    public static void main(String[] args) {

        Estudiante estudiante1 = new Estudiante(
                "Alberto Castro", 20, "Ingeniería de Sistemas");

        Estudiante estudiante2 = new Estudiante(
                "Diego Quispe", 22, "Derecho");

        Estudiante estudiante3 = new Estudiante(
                "Claudia Bautista", 19, "Arquitectura");

        System.out.println("===== LISTA DE ESTUDIANTES =====\n");

        estudiante1.mostrarDatos();
        estudiante2.mostrarDatos();
        estudiante3.mostrarDatos();
    }
}