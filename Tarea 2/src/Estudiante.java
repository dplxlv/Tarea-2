public class Estudiante {
    public String nombre;
    public String carrera;
    private int edad;
    private int creditos;

    public Estudiante(String nombre, String carrera, int edad, int creditos) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.edad = edad;
        this.creditos = creditos;
    }

    public void mostrar() {
        System.out.println(nombre + " - " + carrera);
    }

    public int creditosRestantes() {
        return 100 - creditos;
    }
}