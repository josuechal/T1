package herencia_polimorfismo;

public class Estudiante extends Persona {

    private String carrera;

    public Estudiante(String nombre, String identificacion, String carrera) {
        super(nombre, identificacion);
        this.carrera = carrera;
    }

    public String getCarrera() {
        return carrera;
    }

    @Override
    public String realizarActividad() {
        return nombre + " (Estudiante de " + carrera +
                ") está asistiendo a clases y estudiando.";
    }
}