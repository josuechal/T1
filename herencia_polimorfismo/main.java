package herencia_polimorfismo;

public class main {

    public static void main(String[] args) {

        Persona persona1 = new Estudiante(
                "Carlos López",
                "EST-001",
                "Ingeniería de Sistemas");

        Persona persona2 = new Docente(
                "María Torres",
                "DOC-001",
                "Programación");

        System.out.println("===== HERENCIA Y POLIMORFISMO =====\n");

        System.out.println(persona1.realizarActividad());
        System.out.println(persona2.realizarActividad());
    }
}