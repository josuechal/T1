package fundamentos;

public class Estudiante {

    // Atributos privados
    private String nombre;
    private int edad;
    private String carrera;

    // Constructor
    public Estudiante(String nombre, int edad, String carrera) {
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
    }

    // Métodos Getters
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getCarrera() {
        return carrera;
    }

    // Métodos Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        } else {
            System.out.println("La edad debe ser mayor que cero.");
        }
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    // Método para mostrar información
    public void mostrarDatos() {
        System.out.println("Nombre   : " + nombre);
        System.out.println("Edad     : " + edad);
        System.out.println("Carrera  : " + carrera);
        System.out.println("------------------------------");
    }
}