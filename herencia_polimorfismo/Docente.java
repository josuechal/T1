package herencia_polimorfismo;

public class Docente extends Persona {

    private String especialidad;

    public Docente(String nombre, String identificacion, String especialidad) {
        super(nombre, identificacion);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public String realizarActividad() {
        return nombre + " (Docente de " + especialidad +
                ") está dictando clases y evaluando exámenes.";
    }
}
