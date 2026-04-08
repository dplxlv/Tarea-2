public class Profesor {
    public String nombre;
    public String especialidad;
    private int edad;
    private double salario;

    public Profesor(String nombre, String especialidad, int edad, double salario) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.edad = edad;
        this.salario = salario;
    }

    public void mostrar() {
        System.out.println(nombre + " - " + especialidad);
    }
}